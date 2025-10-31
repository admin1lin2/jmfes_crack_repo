package com.jmfes.digitalpen;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.jmfes.digitalpen.n0 */
/* loaded from: classes.dex */
public class C2283n0 extends RecyclerView.Adapter<b> {

    /* renamed from: f */
    private c f11007f;

    /* renamed from: e */
    private String f11006e = "QuestionRecycleViewAdapter_tag";

    /* renamed from: d */
    private List<QuestionBean> f11005d = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.n0$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ QuestionBean f11008c;

        a(QuestionBean questionBean) {
            this.f11008c = questionBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2283n0.this.f11007f != null) {
                C2283n0.this.f11007f.mo11654a(this.f11008c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.n0$b */
    public class b extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        WebView f11010u;

        /* renamed from: v */
        Button f11011v;

        /* renamed from: w */
        TextView f11012w;

        /* renamed from: x */
        TextView f11013x;

        /* renamed from: y */
        Button f11014y;

        public b(View view) {
            super(view);
            this.f11012w = (TextView) view.findViewById(R.id.txt_name);
            this.f11013x = (TextView) view.findViewById(R.id.txt_mac);
            this.f11010u = (WebView) view.findViewById(R.id.webView_stem);
            this.f11011v = (Button) view.findViewById(R.id.btn_next);
            this.f11014y = (Button) view.findViewById(R.id.btn_detail);
        }
    }

    /* renamed from: com.jmfes.digitalpen.n0$c */
    public interface c {
        /* renamed from: a */
        void mo11654a(QuestionBean questionBean);
    }

    /* renamed from: C */
    public void m12337C(List<QuestionBean> list) {
        this.f11005d.clear();
        this.f11005d.addAll(list);
        Collections.sort(this.f11005d);
        Log.d(this.f11006e, "addDevices mList: " + this.f11005d.size());
        m6025m(0, this.f11005d.size());
    }

    /* renamed from: D */
    public void m12338D() {
        int size = this.f11005d.size();
        this.f11005d.clear();
        m6026n(0, size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo6029q(b bVar, int i6) {
        Button button;
        String str;
        QuestionBean questionBean = this.f11005d.get(i6);
        if (questionBean != null) {
            String str2 = questionBean.getIndex() + ". " + questionBean.getName();
            String save_answers = questionBean.getSave_answers();
            String save_strokes0 = questionBean.getSave_strokes0();
            String correct_state = questionBean.getCorrect_state();
            bVar.f11012w.setText(str2);
            bVar.f11013x.setText(correct_state);
            if (save_answers == "" && save_strokes0 == "") {
                button = bVar.f11014y;
                str = "马上作答";
            } else {
                button = bVar.f11014y;
                str = "查看更多";
            }
            button.setText(str);
        }
        bVar.f11014y.setOnClickListener(new a(questionBean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public b mo6031s(ViewGroup viewGroup, int i6) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.todo_question, viewGroup, false));
    }

    /* renamed from: G */
    public void m12341G(c cVar) {
        this.f11007f = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f11005d.size();
    }
}
