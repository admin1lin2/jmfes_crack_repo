package p089m3;

/* renamed from: m3.c */
/* loaded from: classes.dex */
public class C2982c<T> {

    /* renamed from: m3.c$b */
    public static final class b extends C2982c {

        /* renamed from: a */
        private Exception f13096a;

        public b(Exception exc) {
            super();
            this.f13096a = exc;
        }

        /* renamed from: a */
        public Exception m15210a() {
            return this.f13096a;
        }
    }

    /* renamed from: m3.c$c */
    public static final class c<T> extends C2982c {

        /* renamed from: a */
        private T f13097a;

        public c(T t5) {
            super();
            this.f13097a = t5;
        }

        /* renamed from: a */
        public T m15211a() {
            return this.f13097a;
        }
    }

    private C2982c() {
    }

    public String toString() {
        StringBuilder sb;
        Object m15210a;
        if (this instanceof c) {
            sb = new StringBuilder();
            sb.append("Success[data=");
            m15210a = ((c) this).m15211a();
        } else {
            if (!(this instanceof b)) {
                return "";
            }
            sb = new StringBuilder();
            sb.append("Error[exception=");
            m15210a = ((b) this).m15210a();
        }
        sb.append(m15210a.toString());
        sb.append("]");
        return sb.toString();
    }
}
