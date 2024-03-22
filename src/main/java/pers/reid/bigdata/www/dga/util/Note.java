package pers.reid.bigdata.www.dga.util;

import org.apache.hadoop.fs.LocatedFileStatus;

import java.util.HashMap;

public abstract class Note {
    public abstract HashMap<String, Object> result();
    public abstract void run(LocatedFileStatus f);

}
