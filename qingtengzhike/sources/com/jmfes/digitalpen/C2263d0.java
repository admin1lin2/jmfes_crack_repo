package com.jmfes.digitalpen;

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

/* renamed from: com.jmfes.digitalpen.d0 */
/* loaded from: classes.dex */
public class C2263d0 extends RecyclerView.Adapter<c> {

    /* renamed from: g */
    private d f10937g;

    /* renamed from: e */
    private String f10935e = "MessageViewAdapter_tag";

    /* renamed from: f */
    C2294t f10936f = C2294t.m12374d();

    /* renamed from: d */
    private List<MessageBean> f10934d = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.d0$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ MessageBean f10938c;

        a(MessageBean messageBean) {
            this.f10938c = messageBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2263d0.this.f10937g != null) {
                C2263d0.this.f10937g.mo11891b(this.f10938c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.d0$b */
    class b implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ MessageBean f10940c;

        b(MessageBean messageBean) {
            this.f10940c = messageBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2263d0.this.f10937g != null) {
                C2263d0.this.f10937g.mo11890a(this.f10940c);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.d0$c */
    public class c extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        TextView f10942u;

        /* renamed from: v */
        TextView f10943v;

        /* renamed from: w */
        TextView f10944w;

        /* renamed from: x */
        Button f10945x;

        /* renamed from: y */
        Button f10946y;

        public c(View view) {
            super(view);
            this.f10942u = (TextView) view.findViewById(R.id.messageFr);
            this.f10943v = (TextView) view.findViewById(R.id.message);
            this.f10944w = (TextView) view.findViewById(R.id.messagetime);
            this.f10945x = (Button) view.findViewById(R.id.btn_reply);
            this.f10946y = (Button) view.findViewById(R.id.btn_read);
        }
    }

    /* renamed from: com.jmfes.digitalpen.d0$d */
    public interface d {
        /* renamed from: a */
        void mo11890a(MessageBean messageBean);

        /* renamed from: b */
        void mo11891b(MessageBean messageBean);
    }

    /* renamed from: C */
    public void m12284C(List<MessageBean> list) {
        this.f10934d.clear();
        this.f10934d.addAll(list);
        Collections.sort(this.f10934d);
        Log.d(this.f10935e, "addDevices mList: " + this.f10934d.size());
        m6025m(0, this.f10934d.size());
    }

    /* renamed from: D */
    public void m12285D() {
        int size = this.f10934d.size();
        this.f10934d.clear();
        m6026n(0, size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo6029q(c cVar, int i6) {
        String str;
        MessageBean messageBean = this.f10934d.get(i6);
        if (messageBean != null) {
            String messageFrName = messageBean.getMessageFrName();
            String messageToName = messageBean.getMessageToName();
            String message = messageBean.getMessage();
            str = messageBean.getState();
            cVar.f10942u.setText("发送人：" + messageFrName + "\n接收人：" + messageToName);
            TextView textView = cVar.f10943v;
            StringBuilder sb = new StringBuilder();
            sb.append("信息详情：");
            sb.append(message);
            textView.setText(sb.toString());
            String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(messageBean.getCreatetime() * 1000));
            cVar.f10944w.setText("发送时间：" + format);
        } else {
            str = "";
        }
        if (str.equals("read")) {
            cVar.f10946y.setVisibility(8);
        }
        cVar.f10945x.setOnClickListener(new a(messageBean));
        cVar.f10946y.setOnClickListener(new b(messageBean));
        if (!messageBean.getMessageFr().equals(this.f10936f.m12385k().getAccount())) {
            cVar.f10945x.setVisibility(0);
        } else {
            cVar.f10945x.setVisibility(8);
            cVar.f10946y.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public c mo6031s(ViewGroup viewGroup, int i6) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.adapter_message, viewGroup, false));
    }

    /* renamed from: G */
    public void m12288G(d dVar) {
        this.f10937g = dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f10934d.size();
    }
}
