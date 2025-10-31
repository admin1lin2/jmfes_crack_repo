package androidx.media;

import java.util.Arrays;

/* loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    int f4405a = 0;

    /* renamed from: b */
    int f4406b = 0;

    /* renamed from: c */
    int f4407c = 0;

    /* renamed from: d */
    int f4408d = -1;

    AudioAttributesImplBase() {
    }

    /* renamed from: a */
    public int m5360a() {
        return this.f4406b;
    }

    /* renamed from: b */
    public int m5361b() {
        int i6 = this.f4407c;
        int m5362c = m5362c();
        if (m5362c == 6) {
            i6 |= 4;
        } else if (m5362c == 7) {
            i6 |= 1;
        }
        return i6 & 273;
    }

    /* renamed from: c */
    public int m5362c() {
        int i6 = this.f4408d;
        return i6 != -1 ? i6 : AudioAttributesCompat.m5358a(false, this.f4407c, this.f4405a);
    }

    /* renamed from: d */
    public int m5363d() {
        return this.f4405a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f4406b == audioAttributesImplBase.m5360a() && this.f4407c == audioAttributesImplBase.m5361b() && this.f4405a == audioAttributesImplBase.m5363d() && this.f4408d == audioAttributesImplBase.f4408d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4406b), Integer.valueOf(this.f4407c), Integer.valueOf(this.f4405a), Integer.valueOf(this.f4408d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f4408d != -1) {
            sb.append(" stream=");
            sb.append(this.f4408d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.m5359b(this.f4405a));
        sb.append(" content=");
        sb.append(this.f4406b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f4407c).toUpperCase());
        return sb.toString();
    }
}
