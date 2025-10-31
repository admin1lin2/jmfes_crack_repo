package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.C1906d;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3115w;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;
import org.json.JSONException;
import org.json.JSONObject;
import p075k3.C2621a;

/* loaded from: classes.dex */
public class TodoActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: Y */
    public static final C3115w f10729Y = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f10731D;

    /* renamed from: F */
    private FrameLayout f10733F;

    /* renamed from: G */
    private String f10734G;

    /* renamed from: L */
    private String f10739L;

    /* renamed from: M */
    private String f10740M;

    /* renamed from: N */
    private Long f10741N;

    /* renamed from: Q */
    List<QuestionBean> f10744Q;

    /* renamed from: R */
    Button f10745R;

    /* renamed from: S */
    ActionBar f10746S;

    /* renamed from: T */
    Boolean f10747T;

    /* renamed from: U */
    GridView f10748U;

    /* renamed from: V */
    C2265e0 f10749V;

    /* renamed from: W */
    ArrayList<HashMap<String, Object>> f10750W;

    /* renamed from: C */
    private SimpleDateFormat f10730C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f10732E = true;

    /* renamed from: H */
    private C2294t f10735H = C2294t.m12374d();

    /* renamed from: I */
    LocalDateTime f10736I = null;

    /* renamed from: J */
    LocalDateTime f10737J = null;

    /* renamed from: K */
    final C3116x f10738K = new C3116x();

    /* renamed from: O */
    KeyguardManager f10742O = null;

    /* renamed from: P */
    private KeyguardManager.KeyguardLock f10743P = null;

    /* renamed from: X */
    private List<QuestionBean> f10751X = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.TodoActivity$3 */
    class C22283 implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.TodoActivity$3$a */
        class a extends C2621a<List<QuestionBean>> {
            a() {
            }
        }

        C22283() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, final C3075a0 c3075a0) {
            LocalDateTime now;
            DateTimeFormatter ofPattern;
            String format;
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    TodoActivity todoActivity = TodoActivity.this;
                    now = LocalDateTime.now();
                    todoActivity.f10737J = now;
                    ofPattern = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
                    format = TodoActivity.this.f10737J.format(ofPattern);
                    Log.d("TodoActivity_tag", "getAssignmentDetail request done: " + format);
                }
                String m15415l = c3075a0.m15383c().m15415l();
                final Integer num = (Integer) new JSONObject(m15415l).get("code");
                Log.d("TodoActivity_tag", "respStr1: " + m15415l);
                TodoActivity.this.f10744Q = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                TodoActivity.this.runOnUiThread(new Runnable() { // from class: com.jmfes.digitalpen.TodoActivity.3.2

                    /* renamed from: com.jmfes.digitalpen.TodoActivity$3$2$a */
                    class a implements AdapterView.OnItemClickListener {
                        a() {
                        }

                        @Override // android.widget.AdapterView.OnItemClickListener
                        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                            TodoActivity.this.f10749V.m12307a(i6);
                            TodoActivity.this.f10749V.notifyDataSetChanged();
                            Intent intent = new Intent(TodoActivity.this.f10731D, (Class<?>) TodoActivity.this.f10750W.get(i6).get("dest"));
                            Bundle bundle = new Bundle();
                            bundle.putInt("index", ((Integer) TodoActivity.this.f10750W.get(i6).get("index")).intValue());
                            intent.putExtras(bundle);
                            TodoActivity.this.startActivity(intent);
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String str;
                        Duration between;
                        long millis;
                        if (200 == c3075a0.m15387j() && 200 == num.intValue()) {
                            TodoActivity todoActivity2 = TodoActivity.this;
                            todoActivity2.f10747T = Boolean.FALSE;
                            if (Build.VERSION.SDK_INT >= 26) {
                                between = Duration.between(todoActivity2.f10736I, todoActivity2.f10737J);
                                millis = between.toMillis();
                                str = String.valueOf(millis);
                            } else {
                                str = "";
                            }
                            TodoActivity.this.f10745R.setVisibility(0);
                            TodoActivity.this.f10735H.m12391q(TodoActivity.this.f10744Q);
                            TodoActivity.this.f10750W = new ArrayList<HashMap<String, Object>>() { // from class: com.jmfes.digitalpen.TodoActivity.3.2.1
                            };
                            String str2 = TodoActivity.this.f10740M + "(" + TodoActivity.this.f10744Q.size() + ")" + str;
                            for (int i6 = 0; i6 < TodoActivity.this.f10744Q.size(); i6++) {
                                Integer index = TodoActivity.this.f10744Q.get(i6).getIndex();
                                String questiontypename = TodoActivity.this.f10744Q.get(i6).getQuestiontypename();
                                String save_answers = TodoActivity.this.f10744Q.get(i6).getSave_answers();
                                String save_strokes0 = TodoActivity.this.f10744Q.get(i6).getSave_strokes0();
                                TodoActivity.this.f10750W.add(new HashMap<String, Object>(index, (save_answers.equals("") || save_answers.equals(null)) ? (save_strokes0.equals("") || save_strokes0.equals(null)) ? "__" : "⭕" : save_answers + "", questiontypename) { // from class: com.jmfes.digitalpen.TodoActivity.3.2.2
                                    final /* synthetic */ Integer val$indexStr;
                                    final /* synthetic */ String val$questionTypename;
                                    final /* synthetic */ String val$text;

                                    {
                                        this.val$indexStr = index;
                                        this.val$text = r4;
                                        this.val$questionTypename = questiontypename;
                                        put("image", Integer.valueOf(R.drawable.folder));
                                        put("index", index);
                                        put("text", r4);
                                        put("text2", questiontypename);
                                        put("gridnumber", index + "");
                                        put("dest", TodoDetailActivity.class);
                                    }
                                });
                            }
                            ActionBar actionBar = TodoActivity.this.f10746S;
                            if (actionBar != null) {
                                actionBar.mo270w(str2);
                            }
                            TodoActivity todoActivity3 = TodoActivity.this;
                            TodoActivity todoActivity4 = TodoActivity.this;
                            todoActivity3.f10749V = new C2265e0(todoActivity4.f10750W, todoActivity4.f10731D);
                            TodoActivity todoActivity5 = TodoActivity.this;
                            todoActivity5.f10748U.setAdapter((ListAdapter) todoActivity5.f10749V);
                            TodoActivity.this.f10748U.setOnItemClickListener(new a());
                        }
                    }
                });
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoActivity$a */
    class ViewOnClickListenerC2229a implements View.OnClickListener {
        ViewOnClickListenerC2229a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TodoActivity.this.m12173u0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoActivity$b */
    class C2230b implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.TodoActivity$b$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10760c;

            /* renamed from: f */
            final /* synthetic */ Integer f10761f;

            a(C3075a0 c3075a0, Integer num) {
                this.f10760c = c3075a0;
                this.f10761f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f10760c.m15387j() && 200 == this.f10761f.intValue()) {
                    Intent intent = new Intent(TodoActivity.this, (Class<?>) DoneActivity.class);
                    String account = TodoActivity.this.f10735H.m12385k().getAccount();
                    Bundle bundle = new Bundle();
                    Log.d("TodoActivity_tag", "todo: " + TodoActivity.this.f10741N);
                    TodoActivity.this.f10735H.m12386l(TodoActivity.this.f10741N);
                    bundle.putString("account", account);
                    intent.putExtras(bundle);
                    TodoActivity.this.startActivity(intent);
                }
            }
        }

        C2230b() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                TodoActivity.this.runOnUiThread(new a(c3075a0, (Integer) new JSONObject(c3075a0.m15383c().m15415l()).get("code")));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: s0 */
    private void m12171s0() {
        LocalDateTime now;
        DateTimeFormatter ofPattern;
        String format;
        if (Build.VERSION.SDK_INT >= 26) {
            now = LocalDateTime.now();
            this.f10736I = now;
            ofPattern = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
            format = this.f10736I.format(ofPattern);
            Log.d("TodoActivity_tag", "getAssignmentDetail request start: " + format);
        }
        this.f10741N = this.f10735H.m12376a();
        String str = this.f10739L;
        if (str == "" || str == null) {
            return;
        }
        Log.i("TodoActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", this.f10739L);
        hashMap.put("assignid", this.f10741N);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("TodoActivity_tag", "formdata: " + m11022r);
        this.f10734G = this.f10735H.m12384j();
        this.f10738K.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getAssignmentDetail").m15964a("Authorization", "bearer " + this.f10734G).m15969f(AbstractC3118z.m15973c(m11022r, f10729Y)).m15965b()).mo15439f(new C22283());
    }

    /* renamed from: t0 */
    private void m12172t0() {
        this.f10733F = (FrameLayout) findViewById(R.id.layout_debugging);
        this.f10748U = (GridView) findViewById(R.id.gridView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u0 */
    public void m12173u0() {
        String str = this.f10739L;
        if (str == "" || str == null) {
            return;
        }
        Log.i("TodoActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", this.f10739L);
        hashMap.put("assignid", this.f10741N);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("TodoActivity_tag", "formdata: " + m11022r);
        this.f10734G = this.f10735H.m12384j();
        this.f10738K.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setStudentAssignment").m15964a("Authorization", "bearer " + this.f10734G).m15969f(AbstractC3118z.m15973c(m11022r, f10729Y)).m15965b()).mo15439f(new C2230b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_todo_grid);
        m12172t0();
        this.f10731D = this;
        Bundle extras = getIntent().getExtras();
        this.f10739L = extras.getString("account");
        this.f10740M = extras.getString("title");
        ActionBar m312d0 = m312d0();
        this.f10746S = m312d0;
        if (m312d0 != null) {
            m312d0.mo270w(this.f10740M);
        }
        List<QuestionBean> list = this.f10744Q;
        if (list != null) {
            list.clear();
        }
        this.f10747T = Boolean.TRUE;
        try {
            m12171s0();
        } catch (IOException unused) {
        }
        Button button = (Button) findViewById(R.id.btn_submit);
        this.f10745R = button;
        button.setVisibility(8);
        this.f10745R.setOnClickListener(new ViewOnClickListenerC2229a());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarlinkpen, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("TodoActivity_tag", "onDestroy: TodoActivity");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != R.id.linkpen) {
            return true;
        }
        startActivity(new Intent(this, (Class<?>) MainPenActivity.class));
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f10735H.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 1 && iArr.length > 0 && iArr[0] == 0) {
            Log.d("permissions", "PERMISSION_GRANTED");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            C2261c0.m12264a(this.f10735H.m12385k().getAccount(), this.f10735H.m12383i() + "|" + Settings.Secure.getString(this.f10731D.getContentResolver(), "android_id"), "作业任务（未完成）", "进入页面");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        try {
            if (this.f10747T.booleanValue()) {
                return;
            }
            m12171s0();
        } catch (Exception unused) {
        }
    }
}
