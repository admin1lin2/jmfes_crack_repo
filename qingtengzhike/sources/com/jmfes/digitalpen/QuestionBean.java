package com.jmfes.digitalpen;

import java.io.Serializable;

/* loaded from: classes.dex */
public class QuestionBean implements Serializable, Comparable<QuestionBean> {
    String answer;
    Long assignid;
    String catalogname;
    String correct_answers;
    String correct_state;
    long createtime;
    String custom_answer;
    Integer custom_sub_counts;
    String difficulty;
    String explanation;

    /* renamed from: id */
    Integer f10632id;
    Integer index;
    String maincode;
    String mark;
    String name;
    String new_stem;
    String pointname;
    String questionid;
    String questiontypename;
    String save_answers;
    String save_marks;
    String save_strokes0;
    String save_strokes1;
    String save_strokes2;
    String save_strokes3;
    String score;
    String source;
    String standard_answers;
    String state;
    String stem;
    String subjectName;
    Integer subjectid;
    String title;
    long updatetime;

    @Override // java.lang.Comparable
    public int compareTo(QuestionBean questionBean) {
        return getIndex().intValue() <= questionBean.getIndex().intValue() ? -1 : 1;
    }

    public String getAnswer() {
        return this.answer;
    }

    public Long getAssignid() {
        return this.assignid;
    }

    public String getCatalogname() {
        return this.catalogname;
    }

    public String getCorrect_answers() {
        return this.correct_answers;
    }

    public String getCorrect_state() {
        return this.correct_state;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public String getCustom_answer() {
        return this.custom_answer;
    }

    public Integer getCustom_sub_counts() {
        return this.custom_sub_counts;
    }

    public String getDifficulty() {
        return this.difficulty;
    }

    public String getExplanation() {
        return this.explanation;
    }

    public Integer getId() {
        return this.f10632id;
    }

    public Integer getIndex() {
        return this.index;
    }

    public String getMaincode() {
        return this.maincode;
    }

    public String getMark() {
        return this.mark;
    }

    public String getName() {
        return this.name;
    }

    public String getNew_stem() {
        return this.new_stem;
    }

    public String getPointname() {
        return this.pointname;
    }

    public String getQuestionid() {
        return this.questionid;
    }

    public String getQuestiontypename() {
        return this.questiontypename;
    }

    public String getSave_answers() {
        String str = this.save_answers;
        return str == null ? "" : str;
    }

    public String getSave_marks() {
        return this.save_marks;
    }

    public String getSave_strokes0() {
        String str = this.save_strokes0;
        return str == null ? "" : str;
    }

    public String getSave_strokes1() {
        String str = this.save_strokes1;
        return str == null ? "" : str;
    }

    public String getSave_strokes2() {
        String str = this.save_strokes2;
        return str == null ? "" : str;
    }

    public String getSave_strokes3() {
        String str = this.save_strokes3;
        return str == null ? "" : str;
    }

    public String getScore() {
        return this.score;
    }

    public String getSource() {
        return this.source;
    }

    public String getStandard_answers() {
        String str = this.standard_answers;
        return str == null ? "" : str;
    }

    public String getState() {
        return this.state;
    }

    public String getStem() {
        return this.stem;
    }

    public String getSubjectName() {
        return this.subjectName;
    }

    public Integer getSubjectid() {
        return this.subjectid;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    public void setAnswer(String str) {
        this.answer = str;
    }

    public void setAssignid(Long l6) {
        this.assignid = l6;
    }

    public void setCatalogname(String str) {
        this.catalogname = str;
    }

    public void setCorrect_answers(String str) {
        this.correct_answers = str;
    }

    public void setCorrect_state(String str) {
        this.correct_state = str;
    }

    public void setCreatetime(long j6) {
        this.createtime = j6;
    }

    public void setCustom_answer(String str) {
        this.custom_answer = str;
    }

    public void setCustom_sub_counts(Integer num) {
        this.custom_sub_counts = num;
    }

    public void setDifficulty(String str) {
        this.difficulty = str;
    }

    public void setExplanation(String str) {
        this.explanation = str;
    }

    public void setId(Integer num) {
        this.f10632id = num;
    }

    public void setIndex(Integer num) {
        this.index = num;
    }

    public void setMaincode(String str) {
        this.maincode = str;
    }

    public void setMark(String str) {
        this.mark = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNew_stem(String str) {
        this.new_stem = str;
    }

    public void setPointname(String str) {
        this.pointname = str;
    }

    public void setQuestionid(String str) {
        this.questionid = str;
    }

    public void setQuestiontypename(String str) {
        this.questiontypename = str;
    }

    public void setSave_answers(String str) {
        this.save_answers = str;
    }

    public void setSave_marks(String str) {
        this.save_marks = str;
    }

    public void setSave_strokes0(String str) {
        this.save_strokes0 = str;
    }

    public void setSave_strokes1(String str) {
        this.save_strokes1 = str;
    }

    public void setSave_strokes2(String str) {
        this.save_strokes2 = str;
    }

    public void setSave_strokes3(String str) {
        this.save_strokes3 = str;
    }

    public void setScore(String str) {
        this.score = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setStandard_answers(String str) {
        this.standard_answers = str;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setStem(String str) {
        this.stem = str;
    }

    public void setSubjectName(String str) {
        this.subjectName = str;
    }

    public void setSubjectid(Integer num) {
        this.subjectid = num;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUpdatetime(long j6) {
        this.updatetime = j6;
    }
}
