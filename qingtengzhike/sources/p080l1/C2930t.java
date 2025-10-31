package p080l1;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p045g1.C2470d;
import p045g1.InterfaceC2467a;
import p059i1.InterfaceC2522b;

/* renamed from: l1.t */
/* loaded from: classes.dex */
public class C2930t implements InterfaceC2467a<InputStream> {

    /* renamed from: a */
    private final InterfaceC2522b f12847a;

    public C2930t(InterfaceC2522b interfaceC2522b) {
        this.f12847a = interfaceC2522b;
    }

    @Override // p045g1.InterfaceC2467a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo7970b(InputStream inputStream, File file, C2470d c2470d) {
        byte[] bArr = (byte[]) this.f12847a.mo13419d(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                    } catch (IOException e6) {
                        e = e6;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        this.f12847a.put(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        this.f12847a.put(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                this.f12847a.put(bArr);
                return true;
            } catch (IOException e7) {
                e = e7;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
