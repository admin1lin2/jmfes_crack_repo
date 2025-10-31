package p042f5;

import java.util.logging.Level;
import java.util.logging.LogRecord;

/* renamed from: f5.g */
/* loaded from: classes.dex */
public final class C2456g {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final int m13292b(LogRecord logRecord) {
        if (logRecord.getLevel().intValue() > Level.INFO.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == Level.INFO.intValue() ? 4 : 3;
    }
}
