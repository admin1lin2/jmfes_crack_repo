package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C2706h;

/* loaded from: classes.dex */
public final class JobCancellationException extends CancellationException {
    public final InterfaceC2800g1 job;

    public JobCancellationException(String str, Throwable th, InterfaceC2800g1 interfaceC2800g1) {
        super(str);
        this.job = interfaceC2800g1;
        if (th != null) {
            initCause(th);
        }
    }

    public JobCancellationException createCopy() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof JobCancellationException) {
                JobCancellationException jobCancellationException = (JobCancellationException) obj;
                if (!C2706h.m14200a(jobCancellationException.getMessage(), getMessage()) || !C2706h.m14200a(jobCancellationException.job, this.job) || !C2706h.m14200a(jobCancellationException.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        C2706h.m14202c(message);
        int hashCode = ((message.hashCode() * 31) + this.job.hashCode()) * 31;
        Throwable cause = getCause();
        return hashCode + (cause == null ? 0 : cause.hashCode());
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.job;
    }
}
