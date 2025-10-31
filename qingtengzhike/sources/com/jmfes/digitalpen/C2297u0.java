package com.jmfes.digitalpen;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.jmfes.digitalpen.u0 */
/* loaded from: classes.dex */
public class C2297u0 extends RecyclerView.Adapter<b> {

    /* renamed from: f */
    private c f11074f;

    /* renamed from: e */
    private String f11073e = "WifiViewAdapter_tag";

    /* renamed from: d */
    private List<WifiBean> f11072d = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.u0$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ WifiBean f11075c;

        a(WifiBean wifiBean) {
            this.f11075c = wifiBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2297u0.this.f11074f != null) {
                C2297u0.this.f11074f.mo11762a(this.f11075c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.u0$b */
    public class b extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        TextView f11077u;

        /* renamed from: v */
        Button f11078v;

        public b(View view) {
            super(view);
            this.f11077u = (TextView) view.findViewById(R.id.ssid);
            this.f11078v = (Button) view.findViewById(R.id.btn_connect);
        }
    }

    /* renamed from: com.jmfes.digitalpen.u0$c */
    public interface c {
        /* renamed from: a */
        void mo11762a(WifiBean wifiBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void mo6029q(b bVar, int i6) {
        WifiBean wifiBean = this.f11072d.get(i6);
        if (wifiBean != null) {
            String ssid = wifiBean.getSsid();
            wifiBean.getLevel();
            bVar.f11077u.setText(ssid);
        }
        bVar.f11078v.setOnClickListener(new a(wifiBean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public b mo6031s(ViewGroup viewGroup, int i6) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.adapter_wifi, viewGroup, false));
    }

    /* renamed from: E */
    public void m12402E(c cVar) {
        this.f11074f = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f11072d.size();
    }
}
