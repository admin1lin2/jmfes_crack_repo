package p155x;

import android.database.Cursor;
import android.widget.Filter;

/* renamed from: x.b */
/* loaded from: classes.dex */
class C3462b extends Filter {

    /* renamed from: a */
    a f14424a;

    /* renamed from: x.b$a */
    interface a {
        /* renamed from: a */
        void mo1254a(Cursor cursor);

        /* renamed from: b */
        Cursor mo17069b();

        /* renamed from: c */
        Cursor mo1255c(CharSequence charSequence);

        CharSequence convertToString(Cursor cursor);
    }

    C3462b(a aVar) {
        this.f14424a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f14424a.convertToString((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor mo1255c = this.f14424a.mo1255c(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (mo1255c != null) {
            filterResults.count = mo1255c.getCount();
        } else {
            filterResults.count = 0;
            mo1255c = null;
        }
        filterResults.values = mo1255c;
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor mo17069b = this.f14424a.mo17069b();
        Object obj = filterResults.values;
        if (obj == null || obj == mo17069b) {
            return;
        }
        this.f14424a.mo1254a((Cursor) obj);
    }
}
