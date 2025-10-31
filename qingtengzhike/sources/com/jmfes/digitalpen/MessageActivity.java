package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.DialogInterfaceC0131b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.C2263d0;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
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
public class MessageActivity extends AppCompatActivity {

    /* renamed from: I */
    public static final C3115w f10319I = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private C2294t f10320C = C2294t.m12374d();

    /* renamed from: D */
    final C3116x f10321D = new C3116x();

    /* renamed from: E */
    private Context f10322E;

    /* renamed from: F */
    private String f10323F;

    /* renamed from: G */
    private RecyclerView f10324G;

    /* renamed from: H */
    private C2263d0 f10325H;

    /* renamed from: com.jmfes.digitalpen.MessageActivity$a */
    class C2166a implements C2263d0.d {
        C2166a() {
        }

        @Override // com.jmfes.digitalpen.C2263d0.d
        /* renamed from: a */
        public void mo11890a(MessageBean messageBean) {
            MessageActivity.this.m11889w0(messageBean);
        }

        @Override // com.jmfes.digitalpen.C2263d0.d
        /* renamed from: b */
        public void mo11891b(MessageBean messageBean) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
            try {
                Date parse = simpleDateFormat.parse(simpleDateFormat.format(new Date()));
                Date parse2 = simpleDateFormat.parse("11:30");
                Date parse3 = simpleDateFormat.parse("14:00");
                Date parse4 = simpleDateFormat.parse("17:30");
                Date parse5 = simpleDateFormat.parse("19:00");
                Date parse6 = simpleDateFormat.parse("21:30");
                Date parse7 = simpleDateFormat.parse("22:30");
                Date parse8 = simpleDateFormat.parse("06:30");
                Date parse9 = simpleDateFormat.parse("07:00");
                boolean m11884s0 = MessageActivity.m11884s0(parse, parse2, parse3);
                boolean m11884s02 = MessageActivity.m11884s0(parse, parse4, parse5);
                boolean m11884s03 = MessageActivity.m11884s0(parse, parse6, parse7);
                boolean m11884s04 = MessageActivity.m11884s0(parse, parse8, parse9);
                System.out.println("当前时间是否在时间段内: " + m11884s0);
                if (!m11884s0 && !m11884s02 && !m11884s03 && !m11884s04) {
                    Toast.makeText(MessageActivity.this.f10322E, "家长留言回复时间为每天06:30-07:00、11:30-14:00、17:30-19:00、21:30-22:30", 0).show();
                }
                MessageActivity.this.m11888v0(messageBean);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.MessageActivity$b */
    class ViewOnClickListenerC2167b implements View.OnClickListener {
        ViewOnClickListenerC2167b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                MessageActivity.this.m11885t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.MessageActivity$c */
    class C2168c implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.MessageActivity$c$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10329c;

            /* renamed from: f */
            final /* synthetic */ Integer f10330f;

            a(C3075a0 c3075a0, Integer num) {
                this.f10329c = c3075a0;
                this.f10330f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                Context context;
                String str = "提交失败";
                if (200 == this.f10329c.m15387j() && 200 == this.f10330f.intValue()) {
                    context = MessageActivity.this.f10322E;
                    str = "提交成功";
                } else {
                    context = MessageActivity.this.f10322E;
                }
                Toast.makeText(context, str, 1).show();
            }
        }

        C2168c() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                MessageActivity.this.runOnUiThread(new a(c3075a0, (Integer) new JSONObject(c3075a0.m15383c().m15415l()).get("code")));
            } catch (IOException | JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.MessageActivity$d */
    class DialogInterfaceOnClickListenerC2169d implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ View f10332c;

        /* renamed from: f */
        final /* synthetic */ MessageBean f10333f;

        DialogInterfaceOnClickListenerC2169d(View view, MessageBean messageBean) {
            this.f10332c = view;
            this.f10333f = messageBean;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            try {
                MessageActivity.this.m11887x0(this.f10333f, ((EditText) this.f10332c.findViewById(R.id.new_message)).getText().toString());
            } catch (IOException unused) {
            }
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MessageActivity$e */
    class DialogInterfaceOnClickListenerC2170e implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2170e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MessageActivity$f */
    class C2171f implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.MessageActivity$f$a */
        class a extends C2621a<List<MessageBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.MessageActivity$f$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10338c;

            /* renamed from: f */
            final /* synthetic */ Integer f10339f;

            /* renamed from: g */
            final /* synthetic */ List f10340g;

            b(C3075a0 c3075a0, Integer num, List list) {
                this.f10338c = c3075a0;
                this.f10339f = num;
                this.f10340g = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f10338c.m15387j() && 200 == this.f10339f.intValue()) {
                    MessageActivity.this.f10325H.m12285D();
                    MessageActivity.this.f10325H.m12284C(this.f10340g);
                    MessageActivity.this.f10324G.m5976i1(0);
                }
            }
        }

        C2171f() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("MessageActivity_tag", "getMessage: " + m15415l);
                MessageActivity.this.runOnUiThread(new b(c3075a0, (Integer) new JSONObject(m15415l).get("code"), (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e())));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: s0 */
    public static boolean m11884s0(Date date, Date date2, Date date3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        int i6 = calendar.get(7);
        Log.d("OnlineClass", calendar.getTime().toString());
        Log.d("OnlineClass", i6 + "");
        if (i6 == 1 || i6 == 7) {
            return true;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTime(date2);
        Calendar calendar4 = Calendar.getInstance();
        calendar4.setTime(date3);
        return calendar2.after(calendar3) && calendar2.before(calendar4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t0 */
    public void m11885t0() {
        Log.i("MessageActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        UserBean m12385k = this.f10320C.m12385k();
        HashMap hashMap = new HashMap();
        hashMap.put("account", m12385k.getAccount());
        hashMap.put("state", "");
        Log.d("MessageActivity_tag", "json: " + hashMap.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("MessageActivity_tag", "formdata: " + m11022r);
        this.f10323F = this.f10320C.m12384j();
        this.f10321D.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getMessage").m15964a("Authorization", "bearer " + this.f10323F).m15969f(AbstractC3118z.m15973c(m11022r, f10319I)).m15965b()).mo15439f(new C2171f());
    }

    /* renamed from: u0 */
    private void m11886u0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public void m11887x0(MessageBean messageBean, String str) {
        String messageFr = messageBean.getMessageFr();
        Integer id = messageBean.getId();
        String m12383i = this.f10320C.m12383i();
        Log.i("MessageActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        UserBean m12385k = this.f10320C.m12385k();
        HashMap hashMap = new HashMap();
        hashMap.put("account", m12385k.getAccount());
        hashMap.put("receiver", messageFr);
        hashMap.put("pid", id);
        hashMap.put("message", str);
        hashMap.put("serialNumber", m12383i + "|" + Settings.Secure.getString(this.f10322E.getContentResolver(), "android_id"));
        StringBuilder sb = new StringBuilder();
        sb.append("json: ");
        sb.append(hashMap.toString());
        Log.d("MessageActivity_tag", sb.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("MessageActivity_tag", "formdata: " + m11022r);
        this.f10323F = this.f10320C.m12384j();
        this.f10321D.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setMessage").m15964a("Authorization", "bearer " + this.f10323F).m15969f(AbstractC3118z.m15973c(m11022r, f10319I)).m15965b()).mo15439f(new C2168c());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.message);
        this.f10322E = this;
        m11886u0();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.messageList);
        this.f10324G = recyclerView;
        Log.e("MessageActivity_tag", recyclerView.toString());
        this.f10324G.setLayoutManager(new LinearLayoutManager(this.f10322E, 1, false));
        C2263d0 c2263d0 = new C2263d0();
        this.f10325H = c2263d0;
        this.f10324G.setAdapter(c2263d0);
        this.f10325H.m12288G(new C2166a());
        findViewById(R.id.btn_message_refresh).setOnClickListener(new ViewOnClickListenerC2167b());
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("消息留言");
        }
        try {
            m11885t0();
        } catch (IOException unused) {
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return true;
        }
        onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f10320C.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    /* renamed from: v0 */
    public void m11888v0(MessageBean messageBean) {
        DialogInterfaceC0131b.a aVar = new DialogInterfaceC0131b.a(this);
        aVar.m452f(R.drawable.ic_launcher);
        aVar.m459m("回复 " + messageBean.getMessageFr());
        View inflate = getLayoutInflater().inflate(R.layout.message_reply, (ViewGroup) null);
        aVar.m460n(inflate);
        aVar.m457k("发送", new DialogInterfaceOnClickListenerC2169d(inflate, messageBean));
        aVar.m455i("取消", new DialogInterfaceOnClickListenerC2170e());
        aVar.m461o();
    }

    /* renamed from: w0 */
    public void m11889w0(MessageBean messageBean) {
        Log.d("MessageActivity_tag", "SHOUDAO");
        try {
            try {
                C2261c0.m12264a(this.f10320C.m12385k().getAccount(), this.f10320C.m12383i() + "|" + Settings.Secure.getString(this.f10322E.getContentResolver(), "android_id"), "消息页面", "发送消息");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            m11887x0(messageBean, "收到");
        } catch (IOException unused) {
        }
    }
}
