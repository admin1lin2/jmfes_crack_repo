package com.jmfes.digitalpen;

import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.jmfes.digitalpen.p */
/* loaded from: classes.dex */
public class C2286p extends RecyclerView.Adapter<c> {

    /* renamed from: g */
    private d f11023g;

    /* renamed from: e */
    private String f11021e = "CounselViewAdapter_tag";

    /* renamed from: f */
    C2294t f11022f = C2294t.m12374d();

    /* renamed from: d */
    private List<CounselBean> f11020d = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.p$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ CounselBean f11024c;

        a(CounselBean counselBean) {
            this.f11024c = counselBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2286p.this.f11023g != null) {
                C2286p.this.f11023g.mo11632a(this.f11024c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.p$b */
    class b implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ CounselBean f11026c;

        b(CounselBean counselBean) {
            this.f11026c = counselBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2286p.this.f11023g != null) {
                C2286p.this.f11023g.mo11633b(this.f11026c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.p$c */
    public class c extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        TextView f11028u;

        /* renamed from: v */
        TextView f11029v;

        /* renamed from: w */
        TextView f11030w;

        /* renamed from: x */
        Button f11031x;

        /* renamed from: y */
        Button f11032y;

        public c(View view) {
            super(view);
            this.f11028u = (TextView) view.findViewById(R.id.counselFr);
            this.f11029v = (TextView) view.findViewById(R.id.counsel);
            this.f11030w = (TextView) view.findViewById(R.id.counseltime);
            this.f11031x = (Button) view.findViewById(R.id.btn_reply);
            this.f11032y = (Button) view.findViewById(R.id.btn_read);
        }
    }

    /* renamed from: com.jmfes.digitalpen.p$d */
    public interface d {
        /* renamed from: a */
        void mo11632a(CounselBean counselBean);

        /* renamed from: b */
        void mo11633b(CounselBean counselBean);
    }

    /* renamed from: C */
    public void m12346C(List<CounselBean> list) {
        this.f11020d.clear();
        this.f11020d.addAll(list);
        Collections.sort(this.f11020d);
        Log.d(this.f11021e, "addDevices mList: " + this.f11020d.size());
        m6025m(0, this.f11020d.size());
    }

    /* renamed from: D */
    public void m12347D() {
        int size = this.f11020d.size();
        this.f11020d.clear();
        m6026n(0, size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo6029q(c cVar, int i6) {
        Button button;
        CounselBean counselBean = this.f11020d.get(i6);
        String str = "";
        if (counselBean != null) {
            String counselFrName = counselBean.getCounselFrName();
            counselBean.getCounselToName();
            String counsel = counselBean.getCounsel();
            String state = counselBean.getState();
            cVar.f11028u.setText("辅导教师：" + counselFrName);
            cVar.f11029v.setText(Html.fromHtml("辅导项：" + counsel + ""));
            String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(counselBean.getCreatetime() * 1000));
            cVar.f11030w.setText("发起时间：" + format);
            str = state;
        }
        if (str.equals("read")) {
            cVar.f11032y.setVisibility(8);
        }
        cVar.f11031x.setOnClickListener(new a(counselBean));
        cVar.f11032y.setOnClickListener(new b(counselBean));
        if (counselBean.getCounselFr().equals(this.f11022f.m12385k().getAccount())) {
            cVar.f11031x.setVisibility(8);
            button = cVar.f11032y;
        } else {
            button = cVar.f11031x;
        }
        button.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public c mo6031s(ViewGroup viewGroup, int i6) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.adapter_counsel, viewGroup, false));
    }

    /* renamed from: G */
    public void m12350G(d dVar) {
        this.f11023g = dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f11020d.size();
    }
}
