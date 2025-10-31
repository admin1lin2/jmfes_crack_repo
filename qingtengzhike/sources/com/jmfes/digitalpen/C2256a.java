package com.jmfes.digitalpen;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.jmfes.digitalpen.a */
/* loaded from: classes.dex */
public class C2256a extends RecyclerView.Adapter<b> {

    /* renamed from: f */
    private c f10888f;

    /* renamed from: e */
    private String f10887e = "AssignmentRecycleViewAdapter_tag";

    /* renamed from: d */
    private List<AssignmentBean> f10886d = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.a$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ AssignmentBean f10889c;

        a(AssignmentBean assignmentBean) {
            this.f10889c = assignmentBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2256a.this.f10888f != null) {
                C2256a.this.f10888f.mo11547a(this.f10889c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.a$b */
    public class b extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        TextView f10891u;

        /* renamed from: v */
        TextView f10892v;

        /* renamed from: w */
        Button f10893w;

        public b(View view) {
            super(view);
            this.f10891u = (TextView) view.findViewById(R.id.txt_name);
            this.f10892v = (TextView) view.findViewById(R.id.txt_score_desc);
            this.f10893w = (Button) view.findViewById(R.id.btn_detail);
        }
    }

    /* renamed from: com.jmfes.digitalpen.a$c */
    public interface c {
        /* renamed from: a */
        void mo11547a(AssignmentBean assignmentBean);
    }

    /* renamed from: C */
    public void m12238C(List<AssignmentBean> list) {
        this.f10886d.clear();
        this.f10886d.addAll(list);
        Collections.sort(this.f10886d);
        Log.d(this.f10887e, "addDevices mList: " + this.f10886d.size());
        m6025m(0, this.f10886d.size());
    }

    /* renamed from: D */
    public void m12239D() {
        int size = this.f10886d.size();
        this.f10886d.clear();
        m6026n(0, size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo6029q(b bVar, int i6) {
        AssignmentBean assignmentBean = this.f10886d.get(i6);
        if (assignmentBean != null) {
            String name = assignmentBean.getName();
            long index = assignmentBean.getIndex();
            assignmentBean.getSubjectName();
            assignmentBean.getUpdatetime();
            String scoreDesc = assignmentBean.getScoreDesc();
            bVar.f10891u.setText(index + "." + name);
            if (assignmentBean.getScoreDesc() != "") {
                bVar.f10892v.setVisibility(0);
                bVar.f10892v.setText(scoreDesc);
            }
        }
        bVar.f10891u.setOnClickListener(new a(assignmentBean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public b mo6031s(ViewGroup viewGroup, int i6) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.todo_list, viewGroup, false));
    }

    /* renamed from: G */
    public void m12242G(c cVar) {
        this.f10888f = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f10886d.size();
    }
}
