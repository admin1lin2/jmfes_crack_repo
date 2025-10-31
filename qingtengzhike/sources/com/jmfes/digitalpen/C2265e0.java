package com.jmfes.digitalpen;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.jmfes.digitalpen.e0 */
/* loaded from: classes.dex */
public class C2265e0 extends BaseAdapter {

    /* renamed from: c */
    ArrayList<HashMap<String, Object>> f10966c;

    /* renamed from: f */
    Context f10967f;

    /* renamed from: g */
    HashMap<String, Object> f10968g;

    /* renamed from: h */
    int f10969h = -1;

    public C2265e0(ArrayList<HashMap<String, Object>> arrayList, Context context) {
        this.f10966c = arrayList;
        this.f10967f = context;
    }

    /* renamed from: a */
    public void m12307a(int i6) {
        this.f10969h = i6;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<HashMap<String, Object>> arrayList = this.f10966c;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i6) {
        return this.f10966c.get(i6);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(this.f10967f).inflate(R.layout.mylayout, viewGroup, false);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.imageView);
        TextView textView = (TextView) inflate.findViewById(R.id.textView);
        TextView textView2 = (TextView) inflate.findViewById(R.id.textView2);
        TextView textView3 = (TextView) inflate.findViewById(R.id.gridnumber);
        HashMap<String, Object> hashMap = (HashMap) getItem(i6);
        this.f10968g = hashMap;
        imageView.setImageResource(((Integer) hashMap.get("image")).intValue());
        textView.setText((CharSequence) this.f10968g.get("text"));
        textView2.setText((CharSequence) this.f10968g.get("text2"));
        textView3.setText((CharSequence) this.f10968g.get("gridnumber"));
        if (this.f10969h == i6) {
            inflate.setBackgroundColor(-1);
        }
        return inflate;
    }
}
