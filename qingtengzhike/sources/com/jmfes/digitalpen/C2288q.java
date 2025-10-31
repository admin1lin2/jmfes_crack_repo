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

/* renamed from: com.jmfes.digitalpen.q */
/* loaded from: classes.dex */
public class C2288q extends RecyclerView.Adapter<b> {

    /* renamed from: f */
    private c f11036f;

    /* renamed from: e */
    private String f11035e = "QuestionRecycleViewAdapter_tag";

    /* renamed from: d */
    private List<DocumentBean> f11034d = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.q$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ DocumentBean f11037c;

        a(DocumentBean documentBean) {
            this.f11037c = documentBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2288q.this.f11036f != null) {
                C2288q.this.f11036f.mo11648a(this.f11037c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.q$b */
    public class b extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        Button f11039u;

        /* renamed from: v */
        TextView f11040v;

        /* renamed from: w */
        TextView f11041w;

        /* renamed from: x */
        Button f11042x;

        public b(View view) {
            super(view);
            this.f11040v = (TextView) view.findViewById(R.id.txt_name);
            this.f11041w = (TextView) view.findViewById(R.id.txt_mac);
            this.f11039u = (Button) view.findViewById(R.id.btn_next);
            this.f11042x = (Button) view.findViewById(R.id.btn_detail);
        }
    }

    /* renamed from: com.jmfes.digitalpen.q$c */
    public interface c {
        /* renamed from: a */
        void mo11648a(DocumentBean documentBean);
    }

    /* renamed from: C */
    public void m12352C(List<DocumentBean> list) {
        this.f11034d.clear();
        this.f11034d.addAll(list);
        Collections.sort(this.f11034d);
        Log.d(this.f11035e, "addDevices mList: " + this.f11034d.size());
        m6025m(0, this.f11034d.size());
    }

    /* renamed from: D */
    public void m12353D() {
        int size = this.f11034d.size();
        this.f11034d.clear();
        m6026n(0, size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo6029q(b bVar, int i6) {
        DocumentBean documentBean = this.f11034d.get(i6);
        if (documentBean != null) {
            String name = documentBean.getName();
            String subjectname = documentBean.getSubjectname();
            bVar.f11040v.setText(name);
            bVar.f11041w.setText(subjectname);
        }
        bVar.f11042x.setOnClickListener(new a(documentBean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public b mo6031s(ViewGroup viewGroup, int i6) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.document_item, viewGroup, false));
    }

    /* renamed from: G */
    public void m12356G(c cVar) {
        this.f11036f = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f11034d.size();
    }
}
