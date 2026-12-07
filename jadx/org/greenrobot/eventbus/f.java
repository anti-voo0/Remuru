package org.greenrobot.eventbus;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes7.dex */
public interface f {

    /* JADX INFO: compiled from: Logger.java */
    public static class a {
        public static f a() {
            return od.a.a() ? od.a.b().f114555a : new c();
        }
    }

    /* JADX INFO: compiled from: Logger.java */
    public static class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Logger f116470a;

        public b(String str) {
            this.f116470a = Logger.getLogger(str);
        }

        @Override // org.greenrobot.eventbus.f
        public void a(Level level, String str) {
            this.f116470a.log(level, str);
        }

        @Override // org.greenrobot.eventbus.f
        public void b(Level level, String str, Throwable th) {
            this.f116470a.log(level, str, th);
        }
    }

    /* JADX INFO: compiled from: Logger.java */
    public static class c implements f {
        @Override // org.greenrobot.eventbus.f
        public void a(Level level, String str) {
            System.out.println("[" + level + "] " + str);
        }

        @Override // org.greenrobot.eventbus.f
        public void b(Level level, String str, Throwable th) {
            System.out.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    void a(Level level, String str);

    void b(Level level, String str, Throwable th);
}