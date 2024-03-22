package pers.reid.bigdata.www.dga.util;

import lombok.SneakyThrows;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.LocatedFileStatus;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.RemoteIterator;




public class HDFSParser {


    @SneakyThrows
    public static <T extends Note> T parser(FileSystem fs, Path path, T note) {
        // 判断路径是否存在
        if (!fs.exists(path)) {
            return note;
        }

        RemoteIterator<LocatedFileStatus> iterator = fs.listFiles(path, true);
        while (iterator.hasNext()) {
            LocatedFileStatus f = iterator.next();
            note.run(f);
        }
        return note;
    }
}