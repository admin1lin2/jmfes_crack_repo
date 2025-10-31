package com.jmfes.digitalpen;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tstudy.blepenlib.data.BleDevice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p129s3.C3323a;

/* renamed from: com.jmfes.digitalpen.g0 */
/* loaded from: classes.dex */
public class C2269g0 extends RecyclerView.Adapter<d> {

    /* renamed from: f */
    private e f10973f;

    /* renamed from: e */
    private String f10972e = "MyRecycleViewAdapter_tag";

    /* renamed from: d */
    private List<BleDevice> f10971d = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.g0$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ BleDevice f10974c;

        a(BleDevice bleDevice) {
            this.f10974c = bleDevice;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2269g0.this.f10973f != null) {
                C2269g0.this.f10973f.mo11876a(this.f10974c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.g0$b */
    class b implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ BleDevice f10976c;

        b(BleDevice bleDevice) {
            this.f10976c = bleDevice;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2269g0.this.f10973f != null) {
                C2269g0.this.f10973f.mo11878c(this.f10976c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.g0$c */
    class c implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ BleDevice f10978c;

        c(BleDevice bleDevice) {
            this.f10978c = bleDevice;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2269g0.this.f10973f != null) {
                C2269g0.this.f10973f.mo11877b(this.f10978c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.g0$d */
    public class d extends RecyclerView.AbstractC1086b0 {

        /* renamed from: A */
        Button f10980A;

        /* renamed from: B */
        Button f10981B;

        /* renamed from: C */
        Button f10982C;

        /* renamed from: u */
        ImageView f10984u;

        /* renamed from: v */
        TextView f10985v;

        /* renamed from: w */
        TextView f10986w;

        /* renamed from: x */
        TextView f10987x;

        /* renamed from: y */
        LinearLayout f10988y;

        /* renamed from: z */
        LinearLayout f10989z;

        public d(View view) {
            super(view);
            this.f10984u = (ImageView) view.findViewById(R.id.img_blue);
            this.f10985v = (TextView) view.findViewById(R.id.txt_name);
            this.f10986w = (TextView) view.findViewById(R.id.txt_mac);
            this.f10987x = (TextView) view.findViewById(R.id.txt_rssi);
            this.f10988y = (LinearLayout) view.findViewById(R.id.layout_idle);
            this.f10989z = (LinearLayout) view.findViewById(R.id.layout_connected);
            this.f10980A = (Button) view.findViewById(R.id.btn_disconnect);
            this.f10981B = (Button) view.findViewById(R.id.btn_connect);
            this.f10982C = (Button) view.findViewById(R.id.btn_detail);
        }
    }

    /* renamed from: com.jmfes.digitalpen.g0$e */
    public interface e {
        /* renamed from: a */
        void mo11876a(BleDevice bleDevice);

        /* renamed from: b */
        void mo11877b(BleDevice bleDevice);

        /* renamed from: c */
        void mo11878c(BleDevice bleDevice);
    }

    C2269g0() {
    }

    /* renamed from: C */
    public void m12312C(int i6, BleDevice bleDevice) {
        Log.d("MLIST", this.f10971d.toString());
        int indexOf = this.f10971d.indexOf(bleDevice);
        if (indexOf != -1) {
            this.f10971d.remove(indexOf);
            m6027o(indexOf);
        }
        this.f10971d.add(i6, bleDevice);
        m6024l(i6);
    }

    /* renamed from: D */
    public synchronized void m12313D(BleDevice bleDevice) {
        if (!this.f10971d.contains(bleDevice)) {
            this.f10971d.add(bleDevice);
            Collections.sort(this.f10971d);
            m6024l(this.f10971d.indexOf(bleDevice));
        }
    }

    /* renamed from: E */
    public void m12314E(List<BleDevice> list) {
        this.f10971d.clear();
        this.f10971d.addAll(list);
        Collections.sort(this.f10971d);
        Log.d(this.f10972e, "addDevices mList: " + this.f10971d.size());
        m6025m(0, this.f10971d.size());
    }

    /* renamed from: F */
    public void m12315F() {
        int size = this.f10971d.size();
        this.f10971d.clear();
        m6026n(0, size);
        List<BleDevice> m16691g = C3323a.m16681l().m16691g();
        if (m16691g.size() > 0) {
            m12314E(m16691g);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo6029q(d dVar, int i6) {
        BleDevice bleDevice = this.f10971d.get(i6);
        if (bleDevice != null) {
            boolean m16706w = C3323a.m16681l().m16706w(bleDevice);
            String m12535p = bleDevice.m12535p();
            String m12534o = bleDevice.m12534o();
            int m12536q = bleDevice.m12536q();
            dVar.f10985v.setText(m12535p);
            dVar.f10986w.setText(m12534o);
            dVar.f10987x.setText(String.valueOf(m12536q));
            if (m16706w) {
                dVar.f10984u.setImageResource(R.drawable.link_pen__on);
                dVar.f10985v.setTextColor(-14816842);
                dVar.f10986w.setTextColor(-14816842);
                dVar.f10988y.setVisibility(8);
                dVar.f10989z.setVisibility(0);
            } else {
                dVar.f10984u.setImageResource(R.drawable.link_pen_off);
                dVar.f10985v.setTextColor(-16777216);
                dVar.f10986w.setTextColor(-16777216);
                dVar.f10988y.setVisibility(0);
                dVar.f10989z.setVisibility(8);
            }
        }
        dVar.f10981B.setOnClickListener(new a(bleDevice));
        dVar.f10980A.setOnClickListener(new b(bleDevice));
        dVar.f10982C.setOnClickListener(new c(bleDevice));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public d mo6031s(ViewGroup viewGroup, int i6) {
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.adapter_device, viewGroup, false));
    }

    /* renamed from: I */
    public void m12318I(BleDevice bleDevice) {
        int indexOf = this.f10971d.indexOf(bleDevice);
        if (indexOf != -1) {
            this.f10971d.remove(indexOf);
            m6027o(indexOf);
        }
    }

    /* renamed from: J */
    public void m12319J(e eVar) {
        this.f10973f = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f10971d.size();
    }
}
