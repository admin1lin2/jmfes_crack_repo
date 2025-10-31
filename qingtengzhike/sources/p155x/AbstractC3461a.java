package p155x;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p155x.C3462b;

/* renamed from: x.a */
/* loaded from: classes.dex */
public abstract class AbstractC3461a extends BaseAdapter implements Filterable, C3462b.a {

    /* renamed from: c */
    protected boolean f14414c;

    /* renamed from: f */
    protected boolean f14415f;

    /* renamed from: g */
    protected Cursor f14416g;

    /* renamed from: h */
    protected Context f14417h;

    /* renamed from: i */
    protected int f14418i;

    /* renamed from: j */
    protected a f14419j;

    /* renamed from: k */
    protected DataSetObserver f14420k;

    /* renamed from: l */
    protected C3462b f14421l;

    /* renamed from: x.a$a */
    private class a extends ContentObserver {
        a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z5) {
            AbstractC3461a.this.m17072h();
        }
    }

    /* renamed from: x.a$b */
    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC3461a abstractC3461a = AbstractC3461a.this;
            abstractC3461a.f14414c = true;
            abstractC3461a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC3461a abstractC3461a = AbstractC3461a.this;
            abstractC3461a.f14414c = false;
            abstractC3461a.notifyDataSetInvalidated();
        }
    }

    public AbstractC3461a(Context context, Cursor cursor, boolean z5) {
        m17070e(context, cursor, z5 ? 1 : 2);
    }

    /* renamed from: a */
    public void mo1254a(Cursor cursor) {
        Cursor m17073i = m17073i(cursor);
        if (m17073i != null) {
            m17073i.close();
        }
    }

    @Override // p155x.C3462b.a
    /* renamed from: b */
    public Cursor mo17069b() {
        return this.f14416g;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    /* renamed from: d */
    public abstract void mo1256d(View view, Context context, Cursor cursor);

    /* renamed from: e */
    void m17070e(Context context, Cursor cursor, int i6) {
        b bVar;
        if ((i6 & 1) == 1) {
            i6 |= 2;
            this.f14415f = true;
        } else {
            this.f14415f = false;
        }
        boolean z5 = cursor != null;
        this.f14416g = cursor;
        this.f14414c = z5;
        this.f14417h = context;
        this.f14418i = z5 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i6 & 2) == 2) {
            this.f14419j = new a();
            bVar = new b();
        } else {
            bVar = null;
            this.f14419j = null;
        }
        this.f14420k = bVar;
        if (z5) {
            a aVar = this.f14419j;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f14420k;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: f */
    public abstract View mo17071f(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: g */
    public abstract View mo1257g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f14414c || (cursor = this.f14416g) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f14414c) {
            return null;
        }
        this.f14416g.moveToPosition(i6);
        if (view == null) {
            view = mo17071f(this.f14417h, this.f14416g, viewGroup);
        }
        mo1256d(view, this.f14417h, this.f14416g);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f14421l == null) {
            this.f14421l = new C3462b(this);
        }
        return this.f14421l;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i6) {
        Cursor cursor;
        if (!this.f14414c || (cursor = this.f14416g) == null) {
            return null;
        }
        cursor.moveToPosition(i6);
        return this.f14416g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        Cursor cursor;
        if (this.f14414c && (cursor = this.f14416g) != null && cursor.moveToPosition(i6)) {
            return this.f14416g.getLong(this.f14418i);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f14414c) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f14416g.moveToPosition(i6)) {
            if (view == null) {
                view = mo1257g(this.f14417h, this.f14416g, viewGroup);
            }
            mo1256d(view, this.f14417h, this.f14416g);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i6);
    }

    /* renamed from: h */
    protected void m17072h() {
        Cursor cursor;
        if (!this.f14415f || (cursor = this.f14416g) == null || cursor.isClosed()) {
            return;
        }
        this.f14414c = this.f14416g.requery();
    }

    /* renamed from: i */
    public Cursor m17073i(Cursor cursor) {
        Cursor cursor2 = this.f14416g;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            a aVar = this.f14419j;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f14420k;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f14416g = cursor;
        if (cursor != null) {
            a aVar2 = this.f14419j;
            if (aVar2 != null) {
                cursor.registerContentObserver(aVar2);
            }
            DataSetObserver dataSetObserver2 = this.f14420k;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f14418i = cursor.getColumnIndexOrThrow("_id");
            this.f14414c = true;
            notifyDataSetChanged();
        } else {
            this.f14418i = -1;
            this.f14414c = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
