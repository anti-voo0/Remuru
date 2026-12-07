package com.loc;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: StatisticsManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f91849a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static int f91850b = 20;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f91851c = 20;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<bx> f91852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f91853e;

    /* JADX INFO: compiled from: StatisticsManager.java */
    static class a extends cu {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static int f91854a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static int f91855b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static int f91856c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Context f91857d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private cb f91858f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f91859g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<cb> f91860h;

        a(Context context, int i10) {
            this.f91857d = context;
            this.f91859g = i10;
        }

        @Override // com.loc.cu
        public final void a() {
            String str;
            String str2;
            cb cbVar;
            int i10 = this.f91859g;
            if (i10 == 1) {
                try {
                    if (this.f91857d != null && this.f91858f != null) {
                        synchronized (cc.class) {
                            Context context = this.f91857d;
                            if (context != null && (cbVar = this.f91858f) != null) {
                                cc.a(context, cbVar.a());
                            }
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th = th;
                    str = "stm";
                    str2 = "as";
                }
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        try {
                            if (this.f91857d == null) {
                                return;
                            }
                            bx bxVarA = cd.a(cc.f91852d);
                            cd.a(this.f91857d, bxVarA, au.f91598h, 1000, 307200, "2");
                            if (bxVarA.f91828g == null) {
                                bxVarA.f91828g = new ce(new ci(this.f91857d, new cf(new cj(new cl()))));
                            }
                            bxVarA.f91829h = 3600000;
                            if (TextUtils.isEmpty(bxVarA.f91830i)) {
                                bxVarA.f91830i = "cKey";
                            }
                            if (bxVarA.f91827f == null) {
                                Context context2 = this.f91857d;
                                bxVarA.f91827f = new cp(context2, bxVarA.f91829h, bxVarA.f91830i, new cm(bxVarA.f91822a, new cn(context2, cc.f91849a, cc.f91851c * 1024, cc.f91850b * 1024, "staticUpdate", cc.f91853e * 1024)));
                            }
                            by.a(bxVarA);
                            return;
                        } catch (Throwable th2) {
                            aw.b(th2, "stm", "usd");
                            return;
                        }
                    }
                    return;
                }
                try {
                    synchronized (cc.class) {
                        if (this.f91860h != null && this.f91857d != null) {
                            byte[] byteArray = new byte[0];
                            ByteArrayOutputStream byteArrayOutputStream = null;
                            try {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                try {
                                    for (cb cbVar2 : this.f91860h) {
                                        if (cbVar2 != null) {
                                            byteArrayOutputStream2.write(cbVar2.a());
                                        }
                                    }
                                    byteArray = byteArrayOutputStream2.toByteArray();
                                    try {
                                        byteArrayOutputStream2.close();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th.printStackTrace();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    try {
                                        aw.b(th, "stm", "aStB");
                                        if (byteArrayOutputStream != null) {
                                            try {
                                                byteArrayOutputStream.close();
                                            } catch (Throwable th5) {
                                                th = th5;
                                                th.printStackTrace();
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                            cc.a(this.f91857d, byteArray);
                            return;
                        }
                        return;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str = "stm";
                    str2 = "apb";
                }
            }
            aw.b(th, str, str2);
        }

        a(Context context, int i10, cb cbVar) {
            this(context, i10);
            this.f91858f = cbVar;
        }

        a(Context context, int i10, List<cb> list) {
            this(context, i10);
            this.f91860h = list;
        }
    }

    public static void a(Context context) {
        ct.a().b(new a(context, a.f91856c));
    }

    public static synchronized void b(List<cb> list, Context context) {
        try {
            List<cb> listB = br.b();
            if (listB != null && listB.size() > 0) {
                list.addAll(listB);
            }
        } catch (Throwable unused) {
        }
        a(list, context);
    }

    static /* synthetic */ void a(Context context, byte[] bArr) throws IOException {
        bx bxVarA = cd.a(f91852d);
        cd.a(context, bxVarA, au.f91598h, 1000, 307200, "2");
        if (bxVarA.f91826e == null) {
            bxVarA.f91826e = new bf();
        }
        try {
            by.a(Integer.toString(new Random().nextInt(100)) + Long.toString(System.nanoTime()), bArr, bxVarA);
        } catch (Throwable th) {
            aw.b(th, "stm", "wts");
        }
    }

    public static synchronized void a(cb cbVar, Context context) {
        ct.a().b(new a(context, a.f91854a, cbVar));
    }

    public static synchronized void a(List<cb> list, Context context) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    ct.a().b(new a(context, a.f91855b, list));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void a(boolean z10, int i10) {
        f91849a = z10;
        f91853e = Math.max(0, i10);
    }
}