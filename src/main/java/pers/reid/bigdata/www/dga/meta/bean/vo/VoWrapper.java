package pers.reid.bigdata.www.dga.meta.bean.vo;

import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.apache.calcite.util.Static;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VoWrapper<T> extends JSONObject {
    private Date dt;
    private String msg;
    private Integer code;
    private T data;

    public static <T> VoWrapper<T> init(T data, String msg, Integer code, Date dt) {
        VoWrapper<T> r = new VoWrapper<>();
        r.setDt(dt);
        r.setCode(code);
        r.setMsg(msg);
        r.setData(data);
        return r;
    }

    public static <T> VoWrapper<T> init(T data, String msg, Integer code) {
        return init(data, msg, code, new Date());
    }

    public static <T> VoWrapper<T> init(T data) {
        return init(data, "success.", 200, new Date());
    }



    public static <T> String jsonify(T data, String msg, Integer code, Date dt) {
        return init(data, msg, code, dt).toJSONString();
    }

    public static <T> String jsonify(T data, String msg, Integer code) {
        return jsonify(data, msg, code, new Date());
    }

    public static <T> String jsonify(T data) {
        return jsonify(data, "success.", 200, new Date());
    }

    public static String listJSONify(Long total, Object list) {
        JSONObject r = new JSONObject();
        r.put("total", total);
        r.put("list", list);
        return r.toJSONString();

    }

}