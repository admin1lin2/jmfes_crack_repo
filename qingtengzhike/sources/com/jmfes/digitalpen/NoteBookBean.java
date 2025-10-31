package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class NoteBookBean implements Serializable, Comparable<NoteBookBean> {
    Integer counts;
    Integer course_id;
    String coursename;
    String desc;
    String files;
    Integer index;
    String maincode;
    String name;
    String state;

    @Override // java.lang.Comparable
    public int compareTo(NoteBookBean noteBookBean) {
        return getIndex().intValue() <= noteBookBean.getIndex().intValue() ? -1 : 1;
    }

    public Integer getCounts() {
        return this.counts;
    }

    public Integer getCourse_id() {
        return this.course_id;
    }

    public String getCoursename() {
        return this.coursename;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getFiles() {
        return this.files;
    }

    public Integer getIndex() {
        return this.index;
    }

    public String getMaincode() {
        return this.maincode;
    }

    public String getName() {
        return this.name;
    }

    public String getState() {
        return this.state;
    }

    public void setCounts(Integer num) {
        this.counts = num;
    }

    public void setCourse_id(Integer num) {
        this.course_id = num;
    }

    public void setCoursename(String str) {
        this.coursename = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setFiles(String str) {
        this.files = str;
    }

    public void setIndex(Integer num) {
        this.index = num;
    }

    public void setMaincode(String str) {
        this.maincode = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setState(String str) {
        this.state = str;
    }
}
