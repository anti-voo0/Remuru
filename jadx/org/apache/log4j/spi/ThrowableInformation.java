package org.apache.log4j.spi;

import java.io.Serializable;
import org.apache.log4j.Category;
import org.apache.log4j.DefaultThrowableRenderer;

/* JADX INFO: loaded from: classes7.dex */
public class ThrowableInformation implements Serializable {
    static final long serialVersionUID = -4748765566864322735L;
    private transient Category category;
    private String[] rep;
    private transient Throwable throwable;

    public ThrowableInformation(Throwable th) {
        this.throwable = th;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String[] getThrowableStrRep() {
        try {
            if (this.rep == null) {
                Category category = this.category;
                if (category != null) {
                    LoggerRepository loggerRepository = category.getLoggerRepository();
                    ThrowableRenderer throwableRenderer = loggerRepository instanceof ThrowableRendererSupport ? ((ThrowableRendererSupport) loggerRepository).getThrowableRenderer() : null;
                    if (throwableRenderer == null) {
                        this.rep = DefaultThrowableRenderer.render(this.throwable);
                    } else {
                        this.rep = throwableRenderer.doRender(this.throwable);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (String[]) this.rep.clone();
    }

    public ThrowableInformation(Throwable th, Category category) {
        this.throwable = th;
        this.category = category;
    }

    public ThrowableInformation(String[] strArr) {
        if (strArr != null) {
            this.rep = (String[]) strArr.clone();
        }
    }
}