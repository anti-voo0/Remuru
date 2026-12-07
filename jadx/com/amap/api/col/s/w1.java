package com.amap.api.col.s;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BinaryRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class w1 extends r0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected Context f71520m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected t0 f71521n;

    public w1(Context context, t0 t0Var) {
        if (context != null) {
            this.f71520m = context.getApplicationContext();
        }
        this.f71521n = t0Var;
        w();
    }

    private static byte[] H() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(u0.p("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                return byteArray;
            } catch (Throwable th) {
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                f1.e(th2, "bre", "gbh");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th3) {
                    f1.e(th3, "bre", "gbh");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    f1.e(th4, "bre", "gbh");
                }
            }
        }
    }

    private byte[] I() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            Context context = this.f71520m;
            t0 t0Var = this.f71521n;
            byte[] bArrE = n0.e(context, t0Var != null && "navi".equals(t0Var.d()));
            byteArrayOutputStream.write(u0.o(bArrE.length));
            byteArrayOutputStream.write(bArrE);
            byte[] bArrP = u0.p(F());
            if (bArrP == null || bArrP.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(u0.o(bArrP.length));
                byteArrayOutputStream.write(bArrP);
            }
            byte[] bArrP2 = u0.p(G());
            if (bArrP2 == null || bArrP2.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(u0.o(bArrP2.length));
                byteArrayOutputStream.write(bArrP2);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                return byteArray;
            } catch (Throwable th) {
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                f1.e(th2, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    f1.e(th3, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    f1.e(th4, "bre", "gred");
                }
            }
        }
    }

    private static byte[] J() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                return byteArray;
            } catch (Throwable th) {
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                f1.e(th2, "bre", "grrd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    f1.e(th3, "bre", "grrd");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    f1.e(th4, "bre", "grrd");
                }
            }
        }
    }

    private byte[] K() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrE = E();
            if (bArrE != null && bArrE.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] bArrB = p0.b(bArrE);
                byteArrayOutputStream.write(u0.o(bArrB.length));
                byteArrayOutputStream.write(bArrB);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    return byteArray;
                } catch (Throwable th) {
                    return byteArray;
                }
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray2;
            } catch (Throwable th2) {
                f1.e(th2, "bre", "gred");
                return byteArray2;
            }
        } catch (Throwable th3) {
            try {
                f1.e(th3, "bre", "gred");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    f1.e(th4, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th5) {
                    f1.e(th5, "bre", "gred");
                }
            }
        }
    }

    public abstract byte[] E();

    protected String F() {
        return "2.1";
    }

    public final String G() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.f71521n.f(), this.f71521n.d());
    }

    @Override // com.amap.api.col.s.b2
    public final Map<String, String> n() {
        String strI = k0.i(this.f71520m);
        String strA = n0.a();
        String strC = n0.c(this.f71520m, strA, "key=".concat(String.valueOf(strI)));
        HashMap mapA = b0.a("ts", strA, "key", strI);
        mapA.put("scode", strC);
        return mapA;
    }

    @Override // com.amap.api.col.s.b2
    public final byte[] p() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(H());
            byteArrayOutputStream.write(I());
            byteArrayOutputStream.write(J());
            byteArrayOutputStream.write(K());
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                return byteArray;
            } catch (Throwable th) {
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                f1.e(th2, "bre", "geb");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th3) {
                    f1.e(th3, "bre", "geb");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    f1.e(th4, "bre", "geb");
                }
            }
        }
    }
}