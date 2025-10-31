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

/* renamed from: com.jmfes.digitalpen.r */
/* loaded from: classes.dex */
public class C2290r extends RecyclerView.Adapter<b> {

    /* renamed from: f */
    private c f11047f;

    /* renamed from: e */
    private String f11046e = "QuestionRecycleViewAdapter_tag";

    /* renamed from: d */
    private List<ExamBean> f11045d = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.r$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ ExamBean f11048c;

        a(ExamBean examBean) {
            this.f11048c = examBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2290r.this.f11047f != null) {
                C2290r.this.f11047f.mo11715a(this.f11048c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.r$b */
    public class b extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        Button f11050u;

        /* renamed from: v */
        TextView f11051v;

        /* renamed from: w */
        TextView f11052w;

        /* renamed from: x */
        Button f11053x;

        public b(View view) {
            super(view);
            this.f11051v = (TextView) view.findViewById(R.id.txt_name);
            this.f11052w = (TextView) view.findViewById(R.id.txt_mac);
            this.f11050u = (Button) view.findViewById(R.id.btn_next);
            this.f11053x = (Button) view.findViewById(R.id.btn_detail);
        }
    }

    /* renamed from: com.jmfes.digitalpen.r$c */
    public interface c {
        /* renamed from: a */
        void mo11715a(ExamBean examBean);
    }

    /* renamed from: C */
    public void m12364C(List<ExamBean> list) {
        this.f11045d.clear();
        this.f11045d.addAll(list);
        Collections.sort(this.f11045d);
        Log.d(this.f11046e, "addDevices mList: " + this.f11045d.size());
        m6025m(0, this.f11045d.size());
    }

    /* renamed from: D */
    public void m12365D() {
        int size = this.f11045d.size();
        this.f11045d.clear();
        m6026n(0, size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo6029q(b bVar, int i6) {
        ExamBean examBean = this.f11045d.get(i6);
        if (examBean != null) {
            String examname = examBean.getExamname();
            String allsums = examBean.getAllsums();
            String allsumsrank = examBean.getAllsumsrank();
            bVar.f11051v.setText(examname);
            bVar.f11052w.setText("总分：" + allsums + "   排名：" + allsumsrank);
        }
        bVar.f11053x.setOnClickListener(new a(examBean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public b mo6031s(ViewGroup viewGroup, int i6) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.exam_item, viewGroup, false));
    }

    /* renamed from: G */
    public void m12368G(c cVar) {
        this.f11047f = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f11045d.size();
    }
}
