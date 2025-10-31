package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.C0502a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import p014c.C1358a;
import p014c.C1363f;
import p155x.AbstractC3463c;

/* renamed from: androidx.appcompat.widget.g2 */
/* loaded from: classes.dex */
class ViewOnClickListenerC0288g2 extends AbstractC3463c implements View.OnClickListener {

    /* renamed from: A */
    private int f1405A;

    /* renamed from: B */
    private int f1406B;

    /* renamed from: C */
    private int f1407C;

    /* renamed from: p */
    private final SearchView f1408p;

    /* renamed from: q */
    private final SearchableInfo f1409q;

    /* renamed from: r */
    private final Context f1410r;

    /* renamed from: s */
    private final WeakHashMap<String, Drawable.ConstantState> f1411s;

    /* renamed from: t */
    private final int f1412t;

    /* renamed from: u */
    private boolean f1413u;

    /* renamed from: v */
    private int f1414v;

    /* renamed from: w */
    private ColorStateList f1415w;

    /* renamed from: x */
    private int f1416x;

    /* renamed from: y */
    private int f1417y;

    /* renamed from: z */
    private int f1418z;

    /* renamed from: androidx.appcompat.widget.g2$a */
    private static final class a {

        /* renamed from: a */
        public final TextView f1419a;

        /* renamed from: b */
        public final TextView f1420b;

        /* renamed from: c */
        public final ImageView f1421c;

        /* renamed from: d */
        public final ImageView f1422d;

        /* renamed from: e */
        public final ImageView f1423e;

        public a(View view) {
            this.f1419a = (TextView) view.findViewById(R.id.text1);
            this.f1420b = (TextView) view.findViewById(R.id.text2);
            this.f1421c = (ImageView) view.findViewById(R.id.icon1);
            this.f1422d = (ImageView) view.findViewById(R.id.icon2);
            this.f1423e = (ImageView) view.findViewById(C1363f.edit_query);
        }
    }

    public ViewOnClickListenerC0288g2(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f1413u = false;
        this.f1414v = 1;
        this.f1416x = -1;
        this.f1417y = -1;
        this.f1418z = -1;
        this.f1405A = -1;
        this.f1406B = -1;
        this.f1407C = -1;
        this.f1408p = searchView;
        this.f1409q = searchableInfo;
        this.f1412t = searchView.getSuggestionCommitIconResId();
        this.f1410r = context;
        this.f1411s = weakHashMap;
    }

    /* renamed from: A */
    private void m1239A(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    /* renamed from: j */
    private Drawable m1240j(String str) {
        Drawable.ConstantState constantState = this.f1411s.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* renamed from: k */
    private CharSequence m1241k(CharSequence charSequence) {
        if (this.f1415w == null) {
            TypedValue typedValue = new TypedValue();
            this.f1410r.getTheme().resolveAttribute(C1358a.textColorSearchUrl, typedValue, true);
            this.f1415w = this.f1410r.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1415w, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* renamed from: l */
    private Drawable m1242l(ComponentName componentName) {
        String obj;
        ActivityInfo activityInfo;
        int iconResource;
        PackageManager packageManager = this.f1410r.getPackageManager();
        try {
            activityInfo = packageManager.getActivityInfo(componentName, 128);
            iconResource = activityInfo.getIconResource();
        } catch (PackageManager.NameNotFoundException e6) {
            obj = e6.toString();
        }
        if (iconResource == 0) {
            return null;
        }
        Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
        if (drawable != null) {
            return drawable;
        }
        obj = "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString();
        Log.w("SuggestionsAdapter", obj);
        return null;
    }

    /* renamed from: m */
    private Drawable m1243m(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        if (!this.f1411s.containsKey(flattenToShortString)) {
            Drawable m1242l = m1242l(componentName);
            this.f1411s.put(flattenToShortString, m1242l != null ? m1242l.getConstantState() : null);
            return m1242l;
        }
        Drawable.ConstantState constantState = this.f1411s.get(flattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f1410r.getResources());
    }

    /* renamed from: n */
    public static String m1244n(Cursor cursor, String str) {
        return m1250v(cursor, cursor.getColumnIndex(str));
    }

    /* renamed from: o */
    private Drawable m1245o() {
        Drawable m1243m = m1243m(this.f1409q.getSearchActivity());
        return m1243m != null ? m1243m : this.f1410r.getPackageManager().getDefaultActivityIcon();
    }

    /* renamed from: p */
    private Drawable m1246p(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m1258q(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream openInputStream = this.f1410r.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                return Drawable.createFromStream(openInputStream, null);
            } finally {
                try {
                    openInputStream.close();
                } catch (IOException e6) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e6);
                }
            }
        } catch (FileNotFoundException e7) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e7.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e7.getMessage());
        return null;
    }

    /* renamed from: r */
    private Drawable m1247r(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1410r.getPackageName() + "/" + parseInt;
            Drawable m1240j = m1240j(str2);
            if (m1240j != null) {
                return m1240j;
            }
            Drawable m2899d = C0502a.m2899d(this.f1410r, parseInt);
            m1253z(str2, m2899d);
            return m2899d;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable m1240j2 = m1240j(str);
            if (m1240j2 != null) {
                return m1240j2;
            }
            Drawable m1246p = m1246p(Uri.parse(str));
            m1253z(str, m1246p);
            return m1246p;
        }
    }

    /* renamed from: s */
    private Drawable m1248s(Cursor cursor) {
        int i6 = this.f1405A;
        if (i6 == -1) {
            return null;
        }
        Drawable m1247r = m1247r(cursor.getString(i6));
        return m1247r != null ? m1247r : m1245o();
    }

    /* renamed from: t */
    private Drawable m1249t(Cursor cursor) {
        int i6 = this.f1406B;
        if (i6 == -1) {
            return null;
        }
        return m1247r(cursor.getString(i6));
    }

    /* renamed from: v */
    private static String m1250v(Cursor cursor, int i6) {
        if (i6 == -1) {
            return null;
        }
        try {
            return cursor.getString(i6);
        } catch (Exception e6) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e6);
            return null;
        }
    }

    /* renamed from: x */
    private void m1251x(ImageView imageView, Drawable drawable, int i6) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i6);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    /* renamed from: y */
    private void m1252y(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    /* renamed from: z */
    private void m1253z(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1411s.put(str, drawable.getConstantState());
        }
    }

    @Override // p155x.AbstractC3461a, p155x.C3462b.a
    /* renamed from: a */
    public void mo1254a(Cursor cursor) {
        if (this.f1413u) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo1254a(cursor);
            if (cursor != null) {
                this.f1416x = cursor.getColumnIndex("suggest_text_1");
                this.f1417y = cursor.getColumnIndex("suggest_text_2");
                this.f1418z = cursor.getColumnIndex("suggest_text_2_url");
                this.f1405A = cursor.getColumnIndex("suggest_icon_1");
                this.f1406B = cursor.getColumnIndex("suggest_icon_2");
                this.f1407C = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e6) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e6);
        }
    }

    @Override // p155x.C3462b.a
    /* renamed from: c */
    public Cursor mo1255c(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f1408p.getVisibility() == 0 && this.f1408p.getWindowVisibility() == 0) {
            try {
                Cursor m1259u = m1259u(this.f1409q, charSequence2, 50);
                if (m1259u != null) {
                    m1259u.getCount();
                    return m1259u;
                }
            } catch (RuntimeException e6) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e6);
            }
        }
        return null;
    }

    @Override // p155x.AbstractC3461a, p155x.C3462b.a
    public CharSequence convertToString(Cursor cursor) {
        String m1244n;
        String m1244n2;
        if (cursor == null) {
            return null;
        }
        String m1244n3 = m1244n(cursor, "suggest_intent_query");
        if (m1244n3 != null) {
            return m1244n3;
        }
        if (this.f1409q.shouldRewriteQueryFromData() && (m1244n2 = m1244n(cursor, "suggest_intent_data")) != null) {
            return m1244n2;
        }
        if (!this.f1409q.shouldRewriteQueryFromText() || (m1244n = m1244n(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return m1244n;
    }

    @Override // p155x.AbstractC3461a
    /* renamed from: d */
    public void mo1256d(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i6 = this.f1407C;
        int i7 = i6 != -1 ? cursor.getInt(i6) : 0;
        if (aVar.f1419a != null) {
            m1252y(aVar.f1419a, m1250v(cursor, this.f1416x));
        }
        if (aVar.f1420b != null) {
            String m1250v = m1250v(cursor, this.f1418z);
            CharSequence m1241k = m1250v != null ? m1241k(m1250v) : m1250v(cursor, this.f1417y);
            if (TextUtils.isEmpty(m1241k)) {
                TextView textView = aVar.f1419a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f1419a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f1419a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f1419a.setMaxLines(1);
                }
            }
            m1252y(aVar.f1420b, m1241k);
        }
        ImageView imageView = aVar.f1421c;
        if (imageView != null) {
            m1251x(imageView, m1248s(cursor), 4);
        }
        ImageView imageView2 = aVar.f1422d;
        if (imageView2 != null) {
            m1251x(imageView2, m1249t(cursor), 8);
        }
        int i8 = this.f1414v;
        if (i8 != 2 && (i8 != 1 || (i7 & 1) == 0)) {
            aVar.f1423e.setVisibility(8);
            return;
        }
        aVar.f1423e.setVisibility(0);
        aVar.f1423e.setTag(aVar.f1419a.getText());
        aVar.f1423e.setOnClickListener(this);
    }

    @Override // p155x.AbstractC3463c, p155x.AbstractC3461a
    /* renamed from: g */
    public View mo1257g(Context context, Cursor cursor, ViewGroup viewGroup) {
        View mo1257g = super.mo1257g(context, cursor, viewGroup);
        mo1257g.setTag(new a(mo1257g));
        ((ImageView) mo1257g.findViewById(C1363f.edit_query)).setImageResource(this.f1412t);
        return mo1257g;
    }

    @Override // p155x.AbstractC3461a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i6, view, viewGroup);
        } catch (RuntimeException e6) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e6);
            View mo17071f = mo17071f(this.f1410r, mo17069b(), viewGroup);
            if (mo17071f != null) {
                ((a) mo17071f.getTag()).f1419a.setText(e6.toString());
            }
            return mo17071f;
        }
    }

    @Override // p155x.AbstractC3461a, android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i6, view, viewGroup);
        } catch (RuntimeException e6) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e6);
            View mo1257g = mo1257g(this.f1410r, mo17069b(), viewGroup);
            if (mo1257g != null) {
                ((a) mo1257g.getTag()).f1419a.setText(e6.toString());
            }
            return mo1257g;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m1239A(mo17069b());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m1239A(mo17069b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1408p.m1036S((CharSequence) tag);
        }
    }

    /* renamed from: q */
    Drawable m1258q(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f1410r.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* renamed from: u */
    Cursor m1259u(SearchableInfo searchableInfo, String str, int i6) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i6 > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i6));
        }
        return this.f1410r.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    /* renamed from: w */
    public void m1260w(int i6) {
        this.f1414v = i6;
    }
}
