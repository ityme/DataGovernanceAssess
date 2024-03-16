package pers.reid.bigdata.www.dga.util;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import org.apache.ibatis.annotations.Mapper;


public class ModuleGenerator {

    public static void main(String[] args) {
        moduleGen();
    }

    static class Config {
        // 指定模块名
        static String moduleName = "governance";
        // bean关联的数据库表数组
        static String[] tables = {"governance_metric", "governance_type", "governance_assess_detail"};
        // 数据库连接地址
        static String dbURL = "jdbc:mysql://node101:3306/dga";
        // 数据库登录账号
        static String dbUsername = "root";
        // 数据库登录密码
        static String dbPassword = "000000";
        // 模块生成器执行者 / 模块代码作者
        static String author = "reid";
        // 模块文件夹的存放路径
        static String outputDir = "F:\\Share\\Code\\www\\DataGovernanceAssess\\src\\main\\java";
        // 模块所在包/文件夹的引用地址 xxx
        static String packageReference = "pers.reid.bigdata.www.dga";
        // 要自定义的模板地址, 指明其在resources目录下相对路径.
        static String iWonderTemplateEntity = "template/iWonder.entity.java.ftl";
    }


    public static void moduleGen() {
        FastAutoGenerator.create(Config.dbURL, Config.dbUsername, Config.dbPassword).globalConfig(builder -> {
                    builder.author(Config.author)               // 作者
                            .outputDir(Config.outputDir)    // 输出路径(写到java目录)
                            .commentDate("yyyy-MM-dd").dateType(DateType.ONLY_DATE);  // 选择实体类中的日期类型
                }).packageConfig(builder -> {                 // 各个package 名称
                    builder.parent(Config.packageReference).moduleName(Config.moduleName).entity("bean").service(
                            "service").serviceImpl("service.impl").controller("controller").mapper("mapper");

                }).strategyConfig(builder -> {
                    builder.addInclude(Config.tables).serviceBuilder().formatServiceFileName("%sService")  // 类后缀
                            .formatServiceImplFileName("%sServiceImpl")  // 类后缀
                            .entityBuilder().enableLombok()  // 允许使用lombok
                            .controllerBuilder().formatFileName("%sController")  // 类后缀
                            .enableRestStyle()   // 生成@RestController 否则是@Controller
                            .mapperBuilder()
                            // 生成通用的resultMap 的xml映射
                            .enableBaseResultMap()  // 生成xml映射
                            .superClass(BaseMapper.class)  // 标配
                            .formatMapperFileName("%sMapper")  // 类后缀
                            //.enableFileOverride()   //生成代码覆盖已有文件 谨慎开启
                            .mapperAnnotation(Mapper.class); // 生成代码Mapper上自带@Mapper
                }).templateConfig(builder -> {
                    // 实体类使用我们自定义模板, java之后的文件名后缀,无需指定
                    builder.entity(Config.iWonderTemplateEntity.replace(".ftl", ""));
                }) // 自定义模版
                .templateEngine(new FreemarkerTemplateEngine()) // 使用Freemarker引擎模板，默认的是Velocity引擎模板
                .execute();
    }

}