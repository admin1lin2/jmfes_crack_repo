package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class AssignmentBean implements Serializable, Comparable<AssignmentBean> {
    long createtime;
    int downloadday;
    int downloadmonth;
    int downloadyear;

    /* renamed from: id */
    Long f9474id;
    long index;
    String name;
    Integer orgid;
    String questions;
    String scoreDesc;
    String state;
    String subjectName;
    Integer subjectid;
    String subjectshortname;
    String title;
    long updatetime;

    @Override // java.lang.Comparable
    public int compareTo(AssignmentBean assignmentBean) {
        return getIndex() < assignmentBean.getIndex() ? -1 : 1;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public int getDownloadday() {
        return this.downloadday;
    }

    public int getDownloadmonth() {
        return this.downloadmonth;
    }

    public int getDownloadyear() {
        return this.downloadyear;
    }

    public Long getId() {
        return this.f9474id;
    }

    public long getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public Integer getOrgid() {
        return this.orgid;
    }

    public String getQuestions() {
        return this.questions;
    }

    public String getQuestionsNum() {
        return this.questions;
    }

    public String getScoreDesc() {
        return this.scoreDesc;
    }

    public String getState() {
        return this.state;
    }

    public String getSubjectName() {
        return this.subjectName;
    }

    public Integer getSubjectid() {
        return this.subjectid;
    }

    public String getSubjectshortname() {
        return this.subjectshortname;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    public void setCreatetime(long j6) {
        this.createtime = j6;
    }

    public void setDownloadday(int i6) {
        this.downloadday = i6;
    }

    public void setDownloadmonth(int i6) {
        this.downloadmonth = i6;
    }

    public void setDownloadyear(int i6) {
        this.downloadyear = i6;
    }

    public void setId(Long l6) {
        this.f9474id = l6;
    }

    public void setIndex(long j6) {
        this.index = j6;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrgid(Integer num) {
        this.orgid = num;
    }

    public void setQuestions(String str) {
        this.questions = str;
    }

    public void setScoreDesc(String str) {
        this.scoreDesc = str;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setSubjectName(String str) {
        this.subjectName = str;
    }

    public void setSubjectid(Integer num) {
        this.subjectid = num;
    }

    public void setSubjectshortname(String str) {
        this.subjectshortname = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUpdatetime(long j6) {
        this.updatetime = j6;
    }
}
