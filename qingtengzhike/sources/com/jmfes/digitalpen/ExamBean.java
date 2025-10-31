package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class ExamBean implements Serializable, Comparable<ExamBean> {
    String allsums;
    String allsumsrank;
    String dili;
    String dilirank;
    Integer examid;
    String examname;
    String examtime;
    String eyu;
    String eyurank;
    String huaxue;
    String huaxuerank;
    Integer index;
    String lishi;
    String lishirank;
    String maincode;
    String shengwu;
    String shengwurank;
    String shuxue;
    String shuxuerank;
    String studentcounts;
    String studentname;
    String stydenttype;
    String tiyu;
    String tiyurank;
    String wuli;
    String wulirank;
    String yingyu;
    String yingyurank;
    String yuwen;
    String yuwenrank;
    String zhengzhi;
    String zhengzhirank;

    @Override // java.lang.Comparable
    public int compareTo(ExamBean examBean) {
        return getIndex().intValue() <= examBean.getIndex().intValue() ? -1 : 1;
    }

    public String getAllsums() {
        return this.allsums;
    }

    public String getAllsumsrank() {
        return this.allsumsrank;
    }

    public String getDili() {
        return this.dili;
    }

    public String getDilirank() {
        return this.dilirank;
    }

    public Integer getExamid() {
        return this.examid;
    }

    public String getExamname() {
        return this.examname;
    }

    public String getExamtime() {
        return this.examtime;
    }

    public String getEyu() {
        return this.eyu;
    }

    public String getEyurank() {
        return this.eyurank;
    }

    public String getHuaxue() {
        return this.huaxue;
    }

    public String getHuaxuerank() {
        return this.huaxuerank;
    }

    public Integer getIndex() {
        return this.index;
    }

    public String getLishi() {
        return this.lishi;
    }

    public String getLishirank() {
        return this.lishirank;
    }

    public String getMaincode() {
        return this.maincode;
    }

    public String getShengwu() {
        return this.shengwu;
    }

    public String getShengwurank() {
        return this.shengwurank;
    }

    public String getShuxue() {
        return this.shuxue;
    }

    public String getShuxuerank() {
        return this.shuxuerank;
    }

    public String getStudentcounts() {
        return this.studentcounts;
    }

    public String getStudentname() {
        return this.studentname;
    }

    public String getStydenttype() {
        return this.stydenttype;
    }

    public String getTiyu() {
        return this.tiyu;
    }

    public String getTiyurank() {
        return this.tiyurank;
    }

    public String getWuli() {
        return this.wuli;
    }

    public String getWulirank() {
        return this.wulirank;
    }

    public String getYingyu() {
        return this.yingyu;
    }

    public String getYingyurank() {
        return this.yingyurank;
    }

    public String getYuwen() {
        return this.yuwen;
    }

    public String getYuwenrank() {
        return this.yuwenrank;
    }

    public String getZhengzhi() {
        return this.zhengzhi;
    }

    public String getZhengzhirank() {
        return this.zhengzhirank;
    }

    public void setAllsums(String str) {
        this.allsums = str;
    }

    public void setAllsumsrank(String str) {
        this.allsumsrank = str;
    }

    public void setDili(String str) {
        this.dili = str;
    }

    public void setDilirank(String str) {
        this.dilirank = str;
    }

    public void setExamid(Integer num) {
        this.examid = num;
    }

    public void setExamname(String str) {
        this.examname = str;
    }

    public void setExamtime(String str) {
        this.examtime = str;
    }

    public void setEyu(String str) {
        this.eyu = str;
    }

    public void setEyurank(String str) {
        this.eyurank = str;
    }

    public void setHuaxue(String str) {
        this.huaxue = str;
    }

    public void setHuaxuerank(String str) {
        this.huaxuerank = str;
    }

    public void setIndex(Integer num) {
        this.index = num;
    }

    public void setLishi(String str) {
        this.lishi = str;
    }

    public void setLishirank(String str) {
        this.lishirank = str;
    }

    public void setMaincode(String str) {
        this.maincode = str;
    }

    public void setShengwu(String str) {
        this.shengwu = str;
    }

    public void setShengwurank(String str) {
        this.shengwurank = str;
    }

    public void setShuxue(String str) {
        this.shuxue = str;
    }

    public void setShuxuerank(String str) {
        this.shuxuerank = str;
    }

    public void setStudentcounts(String str) {
        this.studentcounts = str;
    }

    public void setStudentname(String str) {
        this.studentname = str;
    }

    public void setStydenttype(String str) {
        this.stydenttype = str;
    }

    public void setTiyu(String str) {
        this.tiyu = str;
    }

    public void setTiyurank(String str) {
        this.tiyurank = str;
    }

    public void setWuli(String str) {
        this.wuli = str;
    }

    public void setWulirank(String str) {
        this.wulirank = str;
    }

    public void setYingyu(String str) {
        this.yingyu = str;
    }

    public void setYingyurank(String str) {
        this.yingyurank = str;
    }

    public void setYuwen(String str) {
        this.yuwen = str;
    }

    public void setYuwenrank(String str) {
        this.yuwenrank = str;
    }

    public void setZhengzhi(String str) {
        this.zhengzhi = str;
    }

    public void setZhengzhirank(String str) {
        this.zhengzhirank = str;
    }
}
