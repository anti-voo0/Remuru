package androidx.exifinterface.media;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.q2;
import androidx.camera.camera2.internal.y4;
import androidx.collection.n3;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.view.h0;
import androidx.exifinterface.media.c;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: ExifInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static final short A3 = 9;
    public static final short A4 = 2;
    public static final int A5 = 0;
    private static final int A6 = 9;
    private static final byte A7 = -49;
    public static final short B3 = 10;
    public static final short B4 = 3;
    public static final int B5 = 1;
    private static final int B6 = 10;
    private static final byte B7 = -38;
    private static final int C2 = 512;
    public static final short C3 = 11;
    public static final short C4 = 4;
    private static final int C5 = 5000;
    private static final int C6 = 11;
    static final byte C7 = -31;
    public static final int D2 = 0;
    public static final short D3 = 12;
    public static final short D4 = 0;
    private static final int D6 = 12;
    private static final byte D7 = -2;
    public static final int E2 = 1;
    public static final short E3 = 13;
    public static final short E4 = 1;
    private static final int E6 = 13;
    static final byte E7 = -39;
    public static final int F2 = 2;
    public static final short F3 = 14;
    public static final short F4 = 2;
    private static final int F5 = 84;
    private static final int F6 = 8192;
    static final int F7 = 0;
    public static final int G2 = 3;
    public static final short G3 = 15;
    public static final short G4 = 0;
    static final int G7 = 1;
    public static final int H2 = 4;
    public static final short H3 = 16;
    public static final short H4 = 0;
    static final int H7 = 2;
    public static final int I2 = 5;
    public static final short I3 = 17;
    public static final short I4 = 0;
    static final int I7 = 3;
    public static final int J2 = 6;
    public static final short J3 = 18;
    public static final short J4 = 0;
    private static final short J5 = 20306;
    private static final f[] J6;
    static final int J7 = 4;
    public static final int K2 = 7;
    public static final short K3 = 19;
    public static final short K4 = 1;
    private static final short K5 = 21330;
    private static final f[] K6;
    static final int K7 = 5;
    public static final int L2 = 8;
    public static final short L3 = 20;
    public static final short L4 = 2;
    private static final f[] L6;
    static final int L7 = 6;
    public static final short M3 = 21;
    public static final short M4 = 0;
    private static final f[] M6;
    static final int M7 = 7;
    public static final short N3 = 22;
    public static final short N4 = 1;
    private static final int N5 = 8;
    private static final f[] N6;
    static final int N7 = 8;
    public static final short O2 = 1;
    public static final short O3 = 23;
    public static final short O4 = 2;
    private static final int O5 = 12;
    private static final f O6;
    static final int O7 = 9;
    public static final short P2 = 2;
    public static final short P3 = 24;
    public static final short P4 = 3;
    private static final short P5 = 85;
    private static final f[] P6;
    static final int P7 = 10;
    public static final short Q2 = 1;
    public static final short Q3 = 255;
    private static final f[] Q6;
    static final int Q7 = 11;
    public static final short R2 = 2;
    public static final short R3 = 1;
    private static final int R5 = 6;
    private static final f[] R6;
    static final int R7 = 12;
    public static final short S2 = 2;
    public static final short S3 = 4;
    private static final f[] S6;
    static final int S7 = 13;
    public static final short T2 = 3;
    public static final short T3 = 6;
    static final int T6 = 0;
    static final int T7 = 14;
    public static final int U2 = 1;
    public static final short U3 = 8;
    public static final short U4 = 0;
    private static final int U6 = 1;
    private static final Pattern U7;
    public static final int V2 = 65535;
    public static final short V3 = 16;
    public static final short V4 = 1;
    private static final int V6 = 2;
    private static final Pattern V7;
    public static final short W2 = 0;
    public static final short W3 = 24;
    private static final int W5 = 4;
    private static final int W6 = 3;
    private static final Pattern W7;
    public static final short X2 = 1;
    public static final short X3 = 32;
    private static final int X5 = 4;
    static final int X6 = 4;
    private static final Pattern X7;
    public static final short Y2 = 2;
    public static final short Y3 = 64;
    static final int Y6 = 5;
    private static final int Y7 = 19;
    public static final short Z2 = 3;
    public static final short Z3 = 1;
    private static final int Z6 = 6;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public static final short f45743a3 = 4;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    public static final short f45744a4 = 2;

    /* JADX INFO: renamed from: a6, reason: collision with root package name */
    private static final int f45746a6 = 4;

    /* JADX INFO: renamed from: a7, reason: collision with root package name */
    private static final int f45747a7 = 7;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public static final short f45751b3 = 5;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    public static final short f45752b4 = 3;

    /* JADX INFO: renamed from: b7, reason: collision with root package name */
    private static final int f45755b7 = 8;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public static final short f45759c3 = 6;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    public static final short f45760c4 = 4;

    /* JADX INFO: renamed from: c7, reason: collision with root package name */
    private static final int f45763c7 = 9;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public static final short f45767d3 = 7;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    public static final short f45768d4 = 5;

    /* JADX INFO: renamed from: d6, reason: collision with root package name */
    private static final byte f45770d6 = 47;

    /* JADX INFO: renamed from: d7, reason: collision with root package name */
    static final f[][] f45771d7;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public static final short f45775e3 = 8;

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    public static final short f45776e4 = 7;

    /* JADX INFO: renamed from: e7, reason: collision with root package name */
    private static final f[] f45779e7;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public static final short f45783f3 = 0;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    public static final short f45784f4 = 8;

    /* JADX INFO: renamed from: f7, reason: collision with root package name */
    private static final HashMap<Integer, f>[] f45787f7;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public static final short f45791g3 = 1;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    public static final short f45792g4 = 0;

    /* JADX INFO: renamed from: g7, reason: collision with root package name */
    private static final HashMap<String, f>[] f45795g7;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public static final short f45799h3 = 2;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    public static final short f45800h4 = 1;

    /* JADX INFO: renamed from: h7, reason: collision with root package name */
    private static final HashSet<String> f45803h7;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public static final short f45807i3 = 3;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    public static final short f45808i4 = 2;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    public static final short f45809i5 = 0;

    /* JADX INFO: renamed from: i7, reason: collision with root package name */
    private static final HashMap<Integer, Integer> f45811i7;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public static final short f45815j3 = 4;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    public static final short f45816j4 = 3;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    public static final short f45817j5 = 1;

    /* JADX INFO: renamed from: j6, reason: collision with root package name */
    private static final int f45818j6 = 10;

    /* JADX INFO: renamed from: j7, reason: collision with root package name */
    static final Charset f45819j7;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public static final short f45823k3 = 5;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    public static final short f45824k4 = 1;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    public static final int f45825k5 = 1;

    /* JADX INFO: renamed from: k6, reason: collision with root package name */
    private static final int f45826k6 = 4;

    /* JADX INFO: renamed from: k7, reason: collision with root package name */
    static final byte[] f45827k7;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public static final short f45831l3 = 6;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    public static final short f45832l4 = 0;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    public static final int f45833l5 = 2;

    /* JADX INFO: renamed from: l6, reason: collision with root package name */
    private static final int f45834l6 = 4;

    /* JADX INFO: renamed from: l7, reason: collision with root package name */
    private static final byte[] f45835l7;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public static final short f45839m3 = 7;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    public static final short f45840m4 = 1;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    public static final int f45841m5 = 6;

    /* JADX INFO: renamed from: m6, reason: collision with root package name */
    private static SimpleDateFormat f45842m6 = null;

    /* JADX INFO: renamed from: m7, reason: collision with root package name */
    static final byte f45843m7 = -1;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public static final short f45847n3 = 0;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public static final short f45848n4 = 0;

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    public static final int f45849n5 = 7;

    /* JADX INFO: renamed from: n6, reason: collision with root package name */
    private static SimpleDateFormat f45850n6 = null;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public static final short f45855o3 = 1;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    public static final short f45856o4 = 1;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    public static final int f45857o5 = 8;

    /* JADX INFO: renamed from: o6, reason: collision with root package name */
    static final short f45858o6 = 18761;

    /* JADX INFO: renamed from: o7, reason: collision with root package name */
    private static final byte f45859o7 = -64;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public static final short f45863p3 = 2;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public static final short f45864p4 = 2;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    public static final int f45865p5 = 32773;

    /* JADX INFO: renamed from: p6, reason: collision with root package name */
    static final short f45866p6 = 19789;

    /* JADX INFO: renamed from: p7, reason: collision with root package name */
    private static final byte f45867p7 = -63;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public static final short f45871q3 = 3;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    @Deprecated
    public static final int f45872q4 = 0;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    public static final int f45873q5 = 34892;

    /* JADX INFO: renamed from: q7, reason: collision with root package name */
    private static final byte f45875q7 = -62;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public static final short f45879r3 = 4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    @Deprecated
    public static final int f45880r4 = 1;

    /* JADX INFO: renamed from: r6, reason: collision with root package name */
    private static final int f45882r6 = 8;

    /* JADX INFO: renamed from: r7, reason: collision with root package name */
    private static final byte f45883r7 = -61;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    public static final short f45887s3 = 5;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    public static final short f45888s4 = 0;

    /* JADX INFO: renamed from: s6, reason: collision with root package name */
    private static final int f45890s6 = 1;

    /* JADX INFO: renamed from: s7, reason: collision with root package name */
    private static final byte f45891s7 = -59;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public static final short f45895t3 = 6;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    public static final short f45896t4 = 1;

    /* JADX INFO: renamed from: t6, reason: collision with root package name */
    private static final int f45898t6 = 2;

    /* JADX INFO: renamed from: t7, reason: collision with root package name */
    private static final byte f45899t7 = -58;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public static final short f45903u3 = 255;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    public static final short f45904u4 = 0;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    public static final int f45905u5 = 0;

    /* JADX INFO: renamed from: u6, reason: collision with root package name */
    private static final int f45906u6 = 3;

    /* JADX INFO: renamed from: u7, reason: collision with root package name */
    private static final byte f45907u7 = -57;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public static final short f45912v3 = 0;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    public static final short f45913v4 = 1;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    public static final int f45914v5 = 1;

    /* JADX INFO: renamed from: v6, reason: collision with root package name */
    private static final int f45915v6 = 4;

    /* JADX INFO: renamed from: v7, reason: collision with root package name */
    private static final byte f45916v7 = -55;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public static final short f45921w3 = 1;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    public static final short f45922w4 = 2;

    /* JADX INFO: renamed from: w5, reason: collision with root package name */
    public static final int f45923w5 = 2;

    /* JADX INFO: renamed from: w6, reason: collision with root package name */
    private static final int f45924w6 = 5;

    /* JADX INFO: renamed from: w7, reason: collision with root package name */
    private static final byte f45925w7 = -54;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public static final short f45930x3 = 2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    public static final short f45931x4 = 3;

    /* JADX INFO: renamed from: x5, reason: collision with root package name */
    public static final int f45932x5 = 6;

    /* JADX INFO: renamed from: x6, reason: collision with root package name */
    private static final int f45933x6 = 6;

    /* JADX INFO: renamed from: x7, reason: collision with root package name */
    private static final byte f45934x7 = -53;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    public static final short f45939y3 = 3;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    public static final short f45940y4 = 0;

    /* JADX INFO: renamed from: y5, reason: collision with root package name */
    public static final int f45941y5 = 0;

    /* JADX INFO: renamed from: y6, reason: collision with root package name */
    private static final int f45942y6 = 7;

    /* JADX INFO: renamed from: y7, reason: collision with root package name */
    private static final byte f45943y7 = -51;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    public static final short f45948z3 = 4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    public static final short f45949z4 = 1;

    /* JADX INFO: renamed from: z5, reason: collision with root package name */
    public static final int f45950z5 = 1;

    /* JADX INFO: renamed from: z6, reason: collision with root package name */
    private static final int f45951z6 = 8;

    /* JADX INFO: renamed from: z7, reason: collision with root package name */
    private static final byte f45952z7 = -50;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f45954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f45955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, d>[] f45958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<Integer> f45959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteOrder f45960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f45961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f45963k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f45964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f45965m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f45966n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f45967o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f45968p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f45969q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f45970r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f45971s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f45972t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f45973u;
    public static final String Q1 = "GPSDestLatitudeRef";

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public static final String f45878r2 = "ISO";
    public static final String Q4 = "N";
    private static final String Q5 = "PENTAX";

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final String f45812j0 = "MakerNote";
    public static final String I0 = "ApertureValue";

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final String f45813j1 = "GainControl";
    public static final String I1 = "GPSDOP";

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public static final String f45814j2 = "ThumbnailImage";

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String f45748b0 = "ExifVersion";
    public static final String A0 = "OECF";

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final String f45749b1 = "SceneType";
    public static final String A1 = "GPSLongitudeRef";

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final String f45750b2 = "GPSDifferential";
    private static final String A2 = "CameraSettingsIFDPointer";

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    public static final String f45753b5 = "M";
    public static final String Z0 = "SensingMethod";
    public static final String Z1 = "GPSAreaInformation";
    public static final String Z4 = "3";

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final String f45884s0 = "SubSecTimeOriginal";
    public static final String R0 = "FocalLength";

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final String f45885s1 = "BodySerialNumber";
    public static final String R1 = "GPSDestLatitude";

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public static final String f45886s2 = "JpgFromRaw";
    public static final String R4 = "S";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final String f45820k0 = "UserComment";
    public static final String J0 = "BrightnessValue";

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final String f45821k1 = "Contrast";
    public static final String J1 = "GPSSpeedRef";

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    public static final String f45822k2 = "PreviewImageStart";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final String f45756c0 = "FlashpixVersion";
    public static final String B0 = "SensitivityType";

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final String f45757c1 = "CFAPattern";
    public static final String B1 = "GPSLongitude";

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public static final String f45758c2 = "GPSHPositioningError";
    private static final String B2 = "ImageProcessingIFDPointer";

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    public static final String f45761c5 = "N";

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final String f45892t0 = "SubSecTimeDigitized";
    public static final String S0 = "FlashEnergy";

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public static final String f45893t1 = "LensSpecification";
    public static final String S1 = "GPSDestLongitudeRef";

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public static final String f45894t2 = "Xmp";
    public static final String A = "Compression";
    public static final String S4 = "E";
    public static final String B = "PhotometricInterpretation";
    public static final String C = "Orientation";
    public static final String D = "SamplesPerPixel";

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final String f45828l0 = "RelatedSoundFile";
    public static final String E = "PlanarConfiguration";
    public static final String K0 = "ExposureBiasValue";

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final String f45829l1 = "Saturation";
    public static final String F = "YCbCrSubSampling";
    public static final String K1 = "GPSSpeed";

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public static final String f45830l2 = "PreviewImageLength";
    public static final String G = "YCbCrPositioning";
    public static final String H = "XResolution";
    public static final String I = "YResolution";
    public static final String J = "ResolutionUnit";
    public static final String K = "StripOffsets";
    public static final String L = "RowsPerStrip";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final String f45764d0 = "ColorSpace";
    public static final String C0 = "StandardOutputSensitivity";
    public static final String M = "StripByteCounts";

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final String f45765d1 = "CustomRendered";
    public static final String C1 = "GPSAltitudeRef";
    public static final String N = "JPEGInterchangeFormat";

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public static final String f45766d2 = "InteroperabilityIndex";
    public static final String O = "JPEGInterchangeFormatLength";
    public static final String P = "TransferFunction";
    public static final String Q = "WhitePoint";

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    public static final String f45769d5 = "T";
    public static final String R = "PrimaryChromaticities";
    public static final String S = "YCbCrCoefficients";
    public static final String T = "ReferenceBlackWhite";
    public static final String U = "DateTime";
    public static final String V = "ImageDescription";
    public static final String W = "Make";
    public static final String X = "Model";
    public static final String Y = "Software";
    public static final String Z = "Artist";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final String f45900u0 = "ExposureTime";
    public static final String T0 = "SpatialFrequencyResponse";

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final String f45901u1 = "LensMake";
    public static final String T1 = "GPSDestLongitude";

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public static final String f45902u2 = "NewSubfileType";
    public static final String T4 = "W";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final String f45836m0 = "DateTimeOriginal";
    public static final String L0 = "MaxApertureValue";

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final String f45837m1 = "Sharpness";
    public static final String L1 = "GPSTrackRef";

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public static final String f45838m2 = "AspectFrame";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final String f45772e0 = "Gamma";
    public static final String D0 = "RecommendedExposureIndex";

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final String f45773e1 = "ExposureMode";
    public static final String D1 = "GPSAltitude";

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public static final String f45774e2 = "ThumbnailImageLength";

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    public static final String f45777e5 = "M";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f45908v = "ExifInterface";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f45926x = "ImageWidth";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f45935y = "ImageLength";

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final String f45909v0 = "FNumber";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f45944z = "BitsPerSample";
    public static final String U0 = "FocalPlaneXResolution";

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final String f45910v1 = "LensModel";
    public static final String U1 = "GPSDestBearingRef";

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public static final String f45911v2 = "SubfileType";

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final String f45844n0 = "DateTimeDigitized";
    public static final String M0 = "SubjectDistance";

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final String f45845n1 = "DeviceSettingDescription";
    public static final String M1 = "GPSTrack";

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public static final String f45846n2 = "SensorBottomBorder";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final String f45780f0 = "PixelXDimension";
    public static final String E0 = "ISOSpeed";

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final String f45781f1 = "WhiteBalance";
    public static final String E1 = "GPSTimeStamp";

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public static final String f45782f2 = "ThumbnailImageWidth";

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    public static final String f45785f5 = "K";
    private static final String E5 = "FUJIFILMCCD-RAW";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final String f45918w0 = "ExposureProgram";
    public static final String V0 = "FocalPlaneYResolution";

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final String f45919w1 = "LensSerialNumber";
    public static final String V1 = "GPSDestBearing";

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final String f45920w2 = "ExifIFDPointer";

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final String f45852o0 = "OffsetTime";
    public static final String N0 = "MeteringMode";

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final String f45853o1 = "SubjectDistanceRange";
    public static final String N1 = "GPSImgDirectionRef";

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public static final String f45854o2 = "SensorLeftBorder";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String f45788g0 = "PixelYDimension";
    public static final String F0 = "ISOSpeedLatitudeyyy";

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final String f45789g1 = "DigitalZoomRatio";
    public static final String F1 = "GPSSatellites";

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final String f45790g2 = "ThumbnailOrientation";

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    public static final String f45793g5 = "M";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final String f45927x0 = "SpectralSensitivity";
    public static final String W0 = "FocalPlaneResolutionUnit";

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final String f45928x1 = "GPSVersionID";
    public static final String W1 = "GPSDestDistanceRef";

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final String f45929x2 = "GPSInfoIFDPointer";
    public static final String W4 = "A";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final String f45860p0 = "OffsetTimeOriginal";
    public static final String O0 = "LightSource";

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final String f45861p1 = "ImageUniqueID";
    public static final String O1 = "GPSImgDirection";

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final String f45862p2 = "SensorRightBorder";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final String f45796h0 = "ComponentsConfiguration";
    public static final String G0 = "ISOSpeedLatitudezzz";

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final String f45797h1 = "FocalLengthIn35mmFilm";
    public static final String G1 = "GPSStatus";

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public static final String f45798h2 = "DNGVersion";

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    public static final String f45801h5 = "N";

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    @Deprecated
    public static final String f45936y0 = "ISOSpeedRatings";
    public static final String X0 = "SubjectLocation";

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final String f45937y1 = "GPSLatitudeRef";
    public static final String X1 = "GPSDestDistance";

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final String f45938y2 = "InteroperabilityIFDPointer";
    public static final String X4 = "V";

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final String f45868q0 = "OffsetTimeDigitized";
    public static final String P0 = "Flash";

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    @Deprecated
    public static final String f45869q1 = "CameraOwnerName";
    public static final String P1 = "GPSMapDatum";

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public static final String f45870q2 = "SensorTopBorder";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final String f45804i0 = "CompressedBitsPerPixel";
    public static final String H0 = "ShutterSpeedValue";

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final String f45805i1 = "SceneCaptureType";
    public static final String H1 = "GPSMeasureMode";

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public static final String f45806i2 = "DefaultCropSize";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final String f45740a0 = "Copyright";

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final String f45741a1 = "FileSource";

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public static final String f45742a2 = "GPSDateStamp";

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    public static final String f45745a5 = "K";

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final String f45945z0 = "PhotographicSensitivity";
    public static final String Y0 = "ExposureIndex";

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public static final String f45946z1 = "GPSLatitude";
    public static final String Y1 = "GPSProcessingMethod";

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final String f45947z2 = "SubIFDPointer";
    public static final String Y4 = "2";

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final String f45876r0 = "SubSecTime";
    public static final String Q0 = "SubjectArea";

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final String f45877r1 = "CameraOwnerName";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final boolean f45917w = Log.isLoggable("ExifInterface", 3);
    private static final List<Integer> M2 = Arrays.asList(1, 6, 3, 8);
    private static final List<Integer> N2 = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    public static final int[] f45881r5 = {8, 8, 8};

    /* JADX INFO: renamed from: s5, reason: collision with root package name */
    public static final int[] f45889s5 = {4};

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    public static final int[] f45897t5 = {8};

    /* JADX INFO: renamed from: n7, reason: collision with root package name */
    private static final byte f45851n7 = -40;
    static final byte[] D5 = {-1, f45851n7, -1};
    private static final byte[] G5 = {102, 116, 121, 112};
    private static final byte[] H5 = {109, 105, 102, 49};
    private static final byte[] I5 = {104, 101, 105, 99};
    private static final byte[] L5 = {79, 76, 89, 77, 80, 0};
    private static final byte[] M5 = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] S5 = {-119, 80, 78, 71, 13, 10, 26, 10};
    private static final byte[] T5 = {101, 88, 73, 102};
    private static final byte[] U5 = {73, 72, 68, 82};
    private static final byte[] V5 = {73, 69, 78, 68};
    private static final byte[] Y5 = {82, 73, 70, 70};
    private static final byte[] Z5 = {87, 69, 66, 80};

    /* JADX INFO: renamed from: b6, reason: collision with root package name */
    private static final byte[] f45754b6 = {69, 88, 73, 70};

    /* JADX INFO: renamed from: q6, reason: collision with root package name */
    static final byte f45874q6 = 42;

    /* JADX INFO: renamed from: c6, reason: collision with root package name */
    private static final byte[] f45762c6 = {-99, 1, f45874q6};

    /* JADX INFO: renamed from: e6, reason: collision with root package name */
    private static final byte[] f45778e6 = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: f6, reason: collision with root package name */
    private static final byte[] f45786f6 = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: g6, reason: collision with root package name */
    private static final byte[] f45794g6 = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: h6, reason: collision with root package name */
    private static final byte[] f45802h6 = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: i6, reason: collision with root package name */
    private static final byte[] f45810i6 = "ANMF".getBytes(Charset.defaultCharset());
    static final String[] G6 = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] H6 = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] I6 = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: compiled from: ExifInterface.java */
    class a extends MediaDataSource implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f45974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f45975b;

        a(i iVar) {
            this.f45975b = iVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) throws IOException {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f45974a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f45975b.available())) {
                        return -1;
                    }
                    this.f45975b.f(j10);
                    this.f45974a = j10;
                }
                if (i11 > this.f45975b.available()) {
                    i11 = this.f45975b.available();
                }
                int i12 = this.f45975b.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f45974a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f45974a = -1L;
            return -1;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputStream f45983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteOrder f45984b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f45983a = outputStream;
            this.f45984b = byteOrder;
        }

        public void a(ByteOrder byteOrder) {
            this.f45984b = byteOrder;
        }

        public void b(int i10) throws IOException {
            this.f45983a.write(i10);
        }

        public void c(int i10) throws IOException {
            ByteOrder byteOrder = this.f45984b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f45983a.write(i10 & 255);
                this.f45983a.write((i10 >>> 8) & 255);
                this.f45983a.write((i10 >>> 16) & 255);
                this.f45983a.write((i10 >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f45983a.write((i10 >>> 24) & 255);
                this.f45983a.write((i10 >>> 16) & 255);
                this.f45983a.write((i10 >>> 8) & 255);
                this.f45983a.write(i10 & 255);
            }
        }

        public void d(short s10) throws IOException {
            ByteOrder byteOrder = this.f45984b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f45983a.write(s10 & 255);
                this.f45983a.write((s10 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f45983a.write((s10 >>> 8) & 255);
                this.f45983a.write(s10 & 255);
            }
        }

        public void e(long j10) throws IOException {
            if (j10 > 4294967295L) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
            }
            c((int) j10);
        }

        public void f(int i10) throws IOException {
            if (i10 > 65535) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
            }
            d((short) i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f45983a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f45983a.write(bArr, i10, i11);
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f45985e = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f45986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f45987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f45988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f45989d;

        d(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(b.f45819j7);
            return new d(1, bytes.length, bytes);
        }

        public static d b(double d10, ByteOrder byteOrder) {
            return c(new double[]{d10}, byteOrder);
        }

        public static d c(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b.H6[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d10 : dArr) {
                byteBufferWrap.putDouble(d10);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        public static d d(int i10, ByteOrder byteOrder) {
            return e(new int[]{i10}, byteOrder);
        }

        public static d e(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b.H6[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putInt(i10);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        public static d f(h hVar, ByteOrder byteOrder) {
            return g(new h[]{hVar}, byteOrder);
        }

        public static d g(h[] hVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b.H6[10] * hVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (h hVar : hVarArr) {
                byteBufferWrap.putInt((int) hVar.f45994a);
                byteBufferWrap.putInt((int) hVar.f45995b);
            }
            return new d(10, hVarArr.length, byteBufferWrap.array());
        }

        public static d h(String str) {
            byte[] bytes = (str + (char) 0).getBytes(b.f45819j7);
            return new d(2, bytes.length, bytes);
        }

        public static d i(long j10, ByteOrder byteOrder) {
            return j(new long[]{j10}, byteOrder);
        }

        public static d j(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b.H6[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d k(h hVar, ByteOrder byteOrder) {
            return l(new h[]{hVar}, byteOrder);
        }

        public static d l(h[] hVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b.H6[5] * hVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (h hVar : hVarArr) {
                byteBufferWrap.putInt((int) hVar.f45994a);
                byteBufferWrap.putInt((int) hVar.f45995b);
            }
            return new d(5, hVarArr.length, byteBufferWrap.array());
        }

        public static d m(int i10, ByteOrder byteOrder) {
            return n(new int[]{i10}, byteOrder);
        }

        public static d n(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b.H6[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        public double o(ByteOrder byteOrder) throws Throwable {
            Object objR = r(byteOrder);
            if (objR == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objR instanceof String) {
                return Double.parseDouble((String) objR);
            }
            if (objR instanceof long[]) {
                if (((long[]) objR).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objR instanceof int[]) {
                if (((int[]) objR).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objR instanceof double[]) {
                double[] dArr = (double[]) objR;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objR instanceof h[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            h[] hVarArr = (h[]) objR;
            if (hVarArr.length == 1) {
                return hVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int p(ByteOrder byteOrder) throws Throwable {
            Object objR = r(byteOrder);
            if (objR == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objR instanceof String) {
                return Integer.parseInt((String) objR);
            }
            if (objR instanceof long[]) {
                long[] jArr = (long[]) objR;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objR instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objR;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String q(ByteOrder byteOrder) throws Throwable {
            Object objR = r(byteOrder);
            if (objR == null) {
                return null;
            }
            if (objR instanceof String) {
                return (String) objR;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objR instanceof long[]) {
                long[] jArr = (long[]) objR;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objR instanceof int[]) {
                int[] iArr = (int[]) objR;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objR instanceof double[]) {
                double[] dArr = (double[]) objR;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objR instanceof h[])) {
                return null;
            }
            h[] hVarArr = (h[]) objR;
            while (i10 < hVarArr.length) {
                sb2.append(hVarArr[i10].f45994a);
                sb2.append('/');
                sb2.append(hVarArr[i10].f45995b);
                i10++;
                if (i10 != hVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        Object r(ByteOrder byteOrder) throws Throwable {
            C0399b c0399b;
            byte b10;
            byte b11;
            int length = 0;
            C0399b c0399b2 = null;
            try {
                try {
                    c0399b = new C0399b(this.f45989d);
                } catch (IOException unused) {
                    return null;
                }
            } catch (IOException unused2) {
                c0399b = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                c0399b.d(byteOrder);
                switch (this.f45986a) {
                    case 1:
                    case 6:
                        byte[] bArr = this.f45989d;
                        if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                            String str = new String(bArr, b.f45819j7);
                            try {
                                c0399b.close();
                                break;
                            } catch (IOException unused3) {
                            }
                            return str;
                        }
                        String str2 = new String(new char[]{(char) (b10 + 48)});
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused4) {
                        }
                        return str2;
                    case 2:
                    case 7:
                        if (this.f45987b >= b.I6.length) {
                            int i10 = 0;
                            while (true) {
                                byte[] bArr2 = b.I6;
                                if (i10 >= bArr2.length) {
                                    length = bArr2.length;
                                } else if (this.f45989d[i10] == bArr2[i10]) {
                                    i10++;
                                }
                            }
                        }
                        StringBuilder sb2 = new StringBuilder();
                        while (length < this.f45987b && (b11 = this.f45989d[length]) != 0) {
                            if (b11 >= 32) {
                                sb2.append((char) b11);
                            } else {
                                sb2.append('?');
                            }
                            length++;
                        }
                        String string = sb2.toString();
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused5) {
                        }
                        return string;
                    case 3:
                        int[] iArr = new int[this.f45987b];
                        while (length < this.f45987b) {
                            iArr[length] = c0399b.readUnsignedShort();
                            length++;
                        }
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused6) {
                        }
                        return iArr;
                    case 4:
                        long[] jArr = new long[this.f45987b];
                        while (length < this.f45987b) {
                            jArr[length] = c0399b.c();
                            length++;
                        }
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused7) {
                        }
                        return jArr;
                    case 5:
                        h[] hVarArr = new h[this.f45987b];
                        while (length < this.f45987b) {
                            hVarArr[length] = new h(c0399b.c(), c0399b.c());
                            length++;
                        }
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused8) {
                        }
                        return hVarArr;
                    case 8:
                        int[] iArr2 = new int[this.f45987b];
                        while (length < this.f45987b) {
                            iArr2[length] = c0399b.readShort();
                            length++;
                        }
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused9) {
                        }
                        return iArr2;
                    case 9:
                        int[] iArr3 = new int[this.f45987b];
                        while (length < this.f45987b) {
                            iArr3[length] = c0399b.readInt();
                            length++;
                        }
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused10) {
                        }
                        return iArr3;
                    case 10:
                        h[] hVarArr2 = new h[this.f45987b];
                        while (length < this.f45987b) {
                            hVarArr2[length] = new h(c0399b.readInt(), c0399b.readInt());
                            length++;
                        }
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused11) {
                        }
                        return hVarArr2;
                    case 11:
                        double[] dArr = new double[this.f45987b];
                        while (length < this.f45987b) {
                            dArr[length] = c0399b.readFloat();
                            length++;
                        }
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused12) {
                        }
                        return dArr;
                    case 12:
                        double[] dArr2 = new double[this.f45987b];
                        while (length < this.f45987b) {
                            dArr2[length] = c0399b.readDouble();
                            length++;
                        }
                        try {
                            c0399b.close();
                            break;
                        } catch (IOException unused13) {
                        }
                        return dArr2;
                    default:
                        c0399b.close();
                        return null;
                }
            } catch (IOException unused14) {
                if (c0399b != null) {
                    c0399b.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                c0399b2 = c0399b;
                if (c0399b2 != null) {
                    try {
                        c0399b2.close();
                    } catch (IOException unused15) {
                    }
                }
                throw th;
            }
        }

        public int s() {
            return b.H6[this.f45986a] * this.f45987b;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(b.G6[this.f45986a]);
            sb2.append(", data length:");
            return android.support.v4.media.b.a(sb2, this.f45989d.length, ")");
        }

        d(int i10, int i11, long j10, byte[] bArr) {
            this.f45986a = i10;
            this.f45987b = i11;
            this.f45988c = j10;
            this.f45989d = bArr;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f45994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f45995b;

        h(double d10) {
            this((long) (d10 * 10000.0d), 10000L);
        }

        public double a() {
            return this.f45994a / this.f45995b;
        }

        public String toString() {
            return this.f45994a + "/" + this.f45995b;
        }

        h(long j10, long j11) {
            if (j11 == 0) {
                this.f45994a = 0L;
                this.f45995b = 1L;
            } else {
                this.f45994a = j10;
                this.f45995b = j11;
            }
        }
    }

    static {
        f[] fVarArr = {new f("NewSubfileType", 254, 4), new f("SubfileType", 255, 4), new f("ImageWidth", 256, 3, 4), new f("ImageLength", 257, 3, 4), new f("BitsPerSample", 258, 3), new f("Compression", 259, 3), new f("PhotometricInterpretation", 262, 3), new f("ImageDescription", 270, 2), new f("Make", 271, 2), new f("Model", 272, 2), new f("StripOffsets", 273, 3, 4), new f("Orientation", 274, 3), new f("SamplesPerPixel", 277, 3), new f("RowsPerStrip", 278, 3, 4), new f("StripByteCounts", 279, 3, 4), new f("XResolution", 282, 5), new f("YResolution", 283, 5), new f("PlanarConfiguration", 284, 3), new f("ResolutionUnit", 296, 3), new f("TransferFunction", 301, 3), new f("Software", 305, 2), new f("DateTime", 306, 2), new f("Artist", 315, 2), new f("WhitePoint", v.a.f39366s, 5), new f("PrimaryChromaticities", 319, 5), new f("SubIFDPointer", 330, 4), new f("JPEGInterchangeFormat", h0.f43952j, 4), new f("JPEGInterchangeFormatLength", 514, 4), new f("YCbCrCoefficients", 529, 5), new f("YCbCrSubSampling", 530, 3), new f("YCbCrPositioning", 531, 3), new f("ReferenceBlackWhite", 532, 5), new f("Copyright", 33432, 2), new f("ExifIFDPointer", 34665, 4), new f("GPSInfoIFDPointer", 34853, 4), new f("SensorTopBorder", 4, 4), new f("SensorLeftBorder", 5, 4), new f("SensorBottomBorder", 6, 4), new f("SensorRightBorder", 7, 4), new f("ISO", 23, 3), new f("JpgFromRaw", 46, 7), new f("Xmp", 700, 1)};
        J6 = fVarArr;
        f[] fVarArr2 = {new f("ExposureTime", 33434, 5), new f("FNumber", 33437, 5), new f("ExposureProgram", 34850, 3), new f("SpectralSensitivity", 34852, 2), new f("PhotographicSensitivity", 34855, 3), new f("OECF", 34856, 7), new f("SensitivityType", 34864, 3), new f("StandardOutputSensitivity", 34865, 4), new f("RecommendedExposureIndex", 34866, 4), new f("ISOSpeed", 34867, 4), new f("ISOSpeedLatitudeyyy", 34868, 4), new f("ISOSpeedLatitudezzz", 34869, 4), new f("ExifVersion", 36864, 2), new f("DateTimeOriginal", 36867, 2), new f("DateTimeDigitized", 36868, 2), new f("OffsetTime", 36880, 2), new f("OffsetTimeOriginal", 36881, 2), new f("OffsetTimeDigitized", 36882, 2), new f("ComponentsConfiguration", 37121, 7), new f("CompressedBitsPerPixel", 37122, 5), new f("ShutterSpeedValue", 37377, 10), new f("ApertureValue", 37378, 5), new f("BrightnessValue", 37379, 10), new f("ExposureBiasValue", 37380, 10), new f("MaxApertureValue", 37381, 5), new f("SubjectDistance", 37382, 5), new f("MeteringMode", 37383, 3), new f("LightSource", 37384, 3), new f("Flash", 37385, 3), new f("FocalLength", 37386, 5), new f("SubjectArea", 37396, 3), new f("MakerNote", 37500, 7), new f("UserComment", 37510, 7), new f("SubSecTime", 37520, 2), new f("SubSecTimeOriginal", 37521, 2), new f("SubSecTimeDigitized", 37522, 2), new f("FlashpixVersion", org.apache.tools.zip.d.f116355i2, 7), new f("ColorSpace", 40961, 3), new f("PixelXDimension", 40962, 3, 4), new f("PixelYDimension", 40963, 3, 4), new f("RelatedSoundFile", 40964, 2), new f("InteroperabilityIFDPointer", 40965, 4), new f("FlashEnergy", 41483, 5), new f("SpatialFrequencyResponse", 41484, 7), new f("FocalPlaneXResolution", 41486, 5), new f("FocalPlaneYResolution", 41487, 5), new f("FocalPlaneResolutionUnit", 41488, 3), new f("SubjectLocation", 41492, 3), new f("ExposureIndex", 41493, 5), new f("SensingMethod", 41495, 3), new f("FileSource", 41728, 7), new f("SceneType", 41729, 7), new f("CFAPattern", 41730, 7), new f("CustomRendered", 41985, 3), new f("ExposureMode", 41986, 3), new f("WhiteBalance", 41987, 3), new f("DigitalZoomRatio", 41988, 5), new f("FocalLengthIn35mmFilm", 41989, 3), new f("SceneCaptureType", 41990, 3), new f("GainControl", 41991, 3), new f("Contrast", 41992, 3), new f("Saturation", 41993, 3), new f("Sharpness", 41994, 3), new f("DeviceSettingDescription", 41995, 7), new f("SubjectDistanceRange", 41996, 3), new f("ImageUniqueID", 42016, 2), new f("CameraOwnerName", 42032, 2), new f("BodySerialNumber", 42033, 2), new f("LensSpecification", 42034, 5), new f("LensMake", 42035, 2), new f("LensModel", 42036, 2), new f("Gamma", 42240, 5), new f("DNGVersion", 50706, 1), new f("DefaultCropSize", 50720, 3, 4)};
        K6 = fVarArr2;
        f[] fVarArr3 = {new f("GPSVersionID", 0, 1), new f("GPSLatitudeRef", 1, 2), new f("GPSLatitude", 2, 5, 10), new f("GPSLongitudeRef", 3, 2), new f("GPSLongitude", 4, 5, 10), new f("GPSAltitudeRef", 5, 1), new f("GPSAltitude", 6, 5), new f("GPSTimeStamp", 7, 5), new f("GPSSatellites", 8, 2), new f("GPSStatus", 9, 2), new f("GPSMeasureMode", 10, 2), new f("GPSDOP", 11, 5), new f("GPSSpeedRef", 12, 2), new f("GPSSpeed", 13, 5), new f("GPSTrackRef", 14, 2), new f("GPSTrack", 15, 5), new f("GPSImgDirectionRef", 16, 2), new f("GPSImgDirection", 17, 5), new f("GPSMapDatum", 18, 2), new f("GPSDestLatitudeRef", 19, 2), new f("GPSDestLatitude", 20, 5), new f("GPSDestLongitudeRef", 21, 2), new f("GPSDestLongitude", 22, 5), new f("GPSDestBearingRef", 23, 2), new f("GPSDestBearing", 24, 5), new f("GPSDestDistanceRef", 25, 2), new f("GPSDestDistance", 26, 5), new f("GPSProcessingMethod", 27, 7), new f("GPSAreaInformation", 28, 7), new f("GPSDateStamp", 29, 2), new f("GPSDifferential", 30, 3), new f("GPSHPositioningError", 31, 5)};
        L6 = fVarArr3;
        f[] fVarArr4 = {new f("InteroperabilityIndex", 1, 2)};
        M6 = fVarArr4;
        f[] fVarArr5 = {new f("NewSubfileType", 254, 4), new f("SubfileType", 255, 4), new f("ThumbnailImageWidth", 256, 3, 4), new f("ThumbnailImageLength", 257, 3, 4), new f("BitsPerSample", 258, 3), new f("Compression", 259, 3), new f("PhotometricInterpretation", 262, 3), new f("ImageDescription", 270, 2), new f("Make", 271, 2), new f("Model", 272, 2), new f("StripOffsets", 273, 3, 4), new f("ThumbnailOrientation", 274, 3), new f("SamplesPerPixel", 277, 3), new f("RowsPerStrip", 278, 3, 4), new f("StripByteCounts", 279, 3, 4), new f("XResolution", 282, 5), new f("YResolution", 283, 5), new f("PlanarConfiguration", 284, 3), new f("ResolutionUnit", 296, 3), new f("TransferFunction", 301, 3), new f("Software", 305, 2), new f("DateTime", 306, 2), new f("Artist", 315, 2), new f("WhitePoint", v.a.f39366s, 5), new f("PrimaryChromaticities", 319, 5), new f("SubIFDPointer", 330, 4), new f("JPEGInterchangeFormat", h0.f43952j, 4), new f("JPEGInterchangeFormatLength", 514, 4), new f("YCbCrCoefficients", 529, 5), new f("YCbCrSubSampling", 530, 3), new f("YCbCrPositioning", 531, 3), new f("ReferenceBlackWhite", 532, 5), new f("Copyright", 33432, 2), new f("ExifIFDPointer", 34665, 4), new f("GPSInfoIFDPointer", 34853, 4), new f("DNGVersion", 50706, 1), new f("DefaultCropSize", 50720, 3, 4)};
        N6 = fVarArr5;
        O6 = new f("StripOffsets", 273, 3);
        f[] fVarArr6 = {new f("ThumbnailImage", 256, 7), new f("CameraSettingsIFDPointer", 8224, 4), new f("ImageProcessingIFDPointer", 8256, 4)};
        P6 = fVarArr6;
        f[] fVarArr7 = {new f("PreviewImageStart", 257, 4), new f("PreviewImageLength", 258, 4)};
        Q6 = fVarArr7;
        f[] fVarArr8 = {new f("AspectFrame", 4371, 3)};
        R6 = fVarArr8;
        f[] fVarArr9 = {new f("ColorSpace", 55, 3)};
        S6 = fVarArr9;
        f[][] fVarArr10 = {fVarArr, fVarArr2, fVarArr3, fVarArr4, fVarArr5, fVarArr, fVarArr6, fVarArr7, fVarArr8, fVarArr9};
        f45771d7 = fVarArr10;
        f45779e7 = new f[]{new f("SubIFDPointer", 330, 4), new f("ExifIFDPointer", 34665, 4), new f("GPSInfoIFDPointer", 34853, 4), new f("InteroperabilityIFDPointer", 40965, 4), new f("CameraSettingsIFDPointer", 8224, 1), new f("ImageProcessingIFDPointer", 8256, 1)};
        f45787f7 = new HashMap[fVarArr10.length];
        f45795g7 = new HashMap[fVarArr10.length];
        f45803h7 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f45811i7 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f45819j7 = charsetForName;
        f45827k7 = "Exif\u0000\u0000".getBytes(charsetForName);
        f45835l7 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f45842m6 = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f45850n6 = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            f[][] fVarArr11 = f45771d7;
            if (i10 >= fVarArr11.length) {
                HashMap<Integer, Integer> map = f45811i7;
                f[] fVarArr12 = f45779e7;
                map.put(Integer.valueOf(fVarArr12[0].f45990a), 5);
                map.put(Integer.valueOf(fVarArr12[1].f45990a), 1);
                map.put(Integer.valueOf(fVarArr12[2].f45990a), 2);
                map.put(Integer.valueOf(fVarArr12[3].f45990a), 3);
                map.put(Integer.valueOf(fVarArr12[4].f45990a), 7);
                map.put(Integer.valueOf(fVarArr12[5].f45990a), 8);
                U7 = Pattern.compile(".*[1-9].*");
                V7 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                W7 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                X7 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f45787f7[i10] = new HashMap<>();
            f45795g7[i10] = new HashMap<>();
            for (f fVar : fVarArr11[i10]) {
                f45787f7[i10].put(Integer.valueOf(fVar.f45990a), fVar);
                f45795g7[i10].put(fVar.f45991b, fVar);
            }
            i10++;
        }
    }

    public b(@o0 File file) throws Throwable {
        f[][] fVarArr = f45771d7;
        this.f45958f = new HashMap[fVarArr.length];
        this.f45959g = new HashSet(fVarArr.length);
        this.f45960h = ByteOrder.BIG_ENDIAN;
        if (file == null) {
            throw new NullPointerException("file cannot be null");
        }
        O(file.getAbsolutePath());
    }

    private void A(i iVar) throws Throwable {
        d dVar;
        g0(iVar);
        k0(iVar, 0);
        C0(iVar, 0);
        C0(iVar, 5);
        C0(iVar, 4);
        D0();
        if (this.f45956d != 8 || (dVar = this.f45958f[1].get("MakerNote")) == null) {
            return;
        }
        i iVar2 = new i(dVar.f45989d);
        iVar2.d(this.f45960h);
        iVar2.e(6);
        k0(iVar2, 9);
        d dVar2 = this.f45958f[9].get("ColorSpace");
        if (dVar2 != null) {
            this.f45958f[1].put("ColorSpace", dVar2);
        }
    }

    private static boolean A0(int i10) {
        return (i10 == 4 || i10 == 9 || i10 == 13 || i10 == 14) ? false : true;
    }

    private void B0(int i10, int i11) throws Throwable {
        if (this.f45958f[i10].isEmpty() || this.f45958f[i11].isEmpty()) {
            return;
        }
        d dVar = this.f45958f[i10].get("ImageLength");
        d dVar2 = this.f45958f[i10].get("ImageWidth");
        d dVar3 = this.f45958f[i11].get("ImageLength");
        d dVar4 = this.f45958f[i11].get("ImageWidth");
        if (dVar == null || dVar2 == null || dVar3 == null || dVar4 == null) {
            return;
        }
        int iP = dVar.p(this.f45960h);
        int iP2 = dVar2.p(this.f45960h);
        int iP3 = dVar3.p(this.f45960h);
        int iP4 = dVar4.p(this.f45960h);
        if (iP >= iP3 || iP2 >= iP4) {
            return;
        }
        HashMap<String, d>[] mapArr = this.f45958f;
        HashMap<String, d> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    private void C(i iVar) throws Throwable {
        if (f45917w) {
            Objects.toString(iVar);
        }
        A(iVar);
        d dVar = this.f45958f[0].get("JpgFromRaw");
        if (dVar != null) {
            t(new C0399b(dVar.f45989d), (int) dVar.f45988c, 5);
        }
        d dVar2 = this.f45958f[0].get("ISO");
        d dVar3 = this.f45958f[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f45958f[1].put("PhotographicSensitivity", dVar2);
    }

    private void C0(i iVar, int i10) throws Throwable {
        d dVarM;
        d dVarM2;
        d dVar = this.f45958f[i10].get("DefaultCropSize");
        d dVar2 = this.f45958f[i10].get("SensorTopBorder");
        d dVar3 = this.f45958f[i10].get("SensorLeftBorder");
        d dVar4 = this.f45958f[i10].get("SensorBottomBorder");
        d dVar5 = this.f45958f[i10].get("SensorRightBorder");
        if (dVar != null) {
            if (dVar.f45986a == 5) {
                h[] hVarArr = (h[]) dVar.r(this.f45960h);
                if (hVarArr == null || hVarArr.length != 2) {
                    Arrays.toString(hVarArr);
                    return;
                } else {
                    dVarM = d.k(hVarArr[0], this.f45960h);
                    dVarM2 = d.k(hVarArr[1], this.f45960h);
                }
            } else {
                int[] iArr = (int[]) dVar.r(this.f45960h);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    dVarM = d.m(iArr[0], this.f45960h);
                    dVarM2 = d.m(iArr[1], this.f45960h);
                }
            }
            this.f45958f[i10].put("ImageWidth", dVarM);
            this.f45958f[i10].put("ImageLength", dVarM2);
            return;
        }
        if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
            o0(iVar, i10);
            return;
        }
        int iP = dVar2.p(this.f45960h);
        int iP2 = dVar4.p(this.f45960h);
        int iP3 = dVar5.p(this.f45960h);
        int iP4 = dVar3.p(this.f45960h);
        if (iP2 <= iP || iP3 <= iP4) {
            return;
        }
        d dVarM3 = d.m(iP2 - iP, this.f45960h);
        d dVarM4 = d.m(iP3 - iP4, this.f45960h);
        this.f45958f[i10].put("ImageLength", dVarM3);
        this.f45958f[i10].put("ImageWidth", dVarM4);
    }

    private void D(i iVar) throws IOException {
        byte[] bArr = f45827k7;
        iVar.e(bArr.length);
        byte[] bArr2 = new byte[iVar.available()];
        iVar.readFully(bArr2);
        this.f45968p = bArr.length;
        j0(bArr2, 0);
    }

    private void D0() throws Throwable {
        B0(0, 5);
        B0(0, 4);
        B0(5, 4);
        d dVar = this.f45958f[1].get("PixelXDimension");
        d dVar2 = this.f45958f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f45958f[0].put("ImageWidth", dVar);
            this.f45958f[0].put("ImageLength", dVar2);
        }
        if (this.f45958f[4].isEmpty() && b0(this.f45958f[5])) {
            HashMap<String, d>[] mapArr = this.f45958f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        b0(this.f45958f[4]);
        m0(0, "ThumbnailOrientation", "Orientation");
        m0(0, "ThumbnailImageLength", "ImageLength");
        m0(0, "ThumbnailImageWidth", "ImageWidth");
        m0(5, "ThumbnailOrientation", "Orientation");
        m0(5, "ThumbnailImageLength", "ImageLength");
        m0(5, "ThumbnailImageWidth", "ImageWidth");
        m0(4, "Orientation", "ThumbnailOrientation");
        m0(4, "ImageLength", "ThumbnailImageLength");
        m0(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private int E0(c cVar) throws IOException {
        char c10;
        char c11;
        long j10;
        f[][] fVarArr = f45771d7;
        int[] iArr = new int[fVarArr.length];
        int[] iArr2 = new int[fVarArr.length];
        for (f fVar : f45779e7) {
            l0(fVar.f45991b);
        }
        if (this.f45961i) {
            if (this.f45962j) {
                l0("StripOffsets");
                l0("StripByteCounts");
            } else {
                l0("JPEGInterchangeFormat");
                l0("JPEGInterchangeFormatLength");
            }
        }
        for (int i10 = 0; i10 < f45771d7.length; i10++) {
            for (Object obj : this.f45958f[i10].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f45958f[i10].remove(entry.getKey());
                }
            }
        }
        long j11 = 0;
        if (!this.f45958f[1].isEmpty()) {
            this.f45958f[0].put(f45779e7[1].f45991b, d.i(0L, this.f45960h));
        }
        if (!this.f45958f[2].isEmpty()) {
            this.f45958f[0].put(f45779e7[2].f45991b, d.i(0L, this.f45960h));
        }
        if (this.f45958f[3].isEmpty()) {
            c10 = 2;
        } else {
            c10 = 2;
            this.f45958f[1].put(f45779e7[3].f45991b, d.i(0L, this.f45960h));
        }
        if (!this.f45961i) {
            c11 = 3;
        } else if (this.f45962j) {
            this.f45958f[4].put("StripOffsets", d.m(0, this.f45960h));
            this.f45958f[4].put("StripByteCounts", d.m(this.f45965m, this.f45960h));
            c11 = 3;
        } else {
            this.f45958f[4].put("JPEGInterchangeFormat", d.i(0L, this.f45960h));
            c11 = 3;
            this.f45958f[4].put("JPEGInterchangeFormatLength", d.i(this.f45965m, this.f45960h));
        }
        for (int i11 = 0; i11 < f45771d7.length; i11++) {
            Iterator<Map.Entry<String, d>> it = this.f45958f[i11].entrySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int iS = it.next().getValue().s();
                if (iS > 4) {
                    i12 += iS;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < f45771d7.length; i13++) {
            if (!this.f45958f[i13].isEmpty()) {
                iArr[i13] = size;
                size = (this.f45958f[i13].size() * 12) + 6 + iArr2[i13] + size;
            }
        }
        if (this.f45961i) {
            if (this.f45962j) {
                this.f45958f[4].put("StripOffsets", d.m(size, this.f45960h));
            } else {
                this.f45958f[4].put("JPEGInterchangeFormat", d.i(size, this.f45960h));
            }
            this.f45964l = size;
            size += this.f45965m;
        }
        if (this.f45956d == 4) {
            size += 8;
        }
        if (f45917w) {
            for (int i14 = 0; i14 < f45771d7.length; i14++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i14), Integer.valueOf(iArr[i14]), Integer.valueOf(this.f45958f[i14].size()), Integer.valueOf(iArr2[i14]), Integer.valueOf(size));
            }
        }
        if (!this.f45958f[1].isEmpty()) {
            this.f45958f[0].put(f45779e7[1].f45991b, d.i(iArr[1], this.f45960h));
        }
        if (!this.f45958f[c10].isEmpty()) {
            this.f45958f[0].put(f45779e7[c10].f45991b, d.i(iArr[c10], this.f45960h));
        }
        if (!this.f45958f[c11].isEmpty()) {
            this.f45958f[1].put(f45779e7[c11].f45991b, d.i(iArr[c11], this.f45960h));
        }
        int i15 = this.f45956d;
        if (i15 == 4) {
            if (size > 65535) {
                throw new IllegalStateException(y4.a("Size of exif data (", size, " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
            }
            cVar.f(size);
            cVar.write(f45827k7);
        } else if (i15 == 13) {
            cVar.c(size);
            cVar.write(T5);
        } else if (i15 == 14) {
            cVar.write(f45754b6);
            cVar.c(size);
        }
        cVar.d(this.f45960h == ByteOrder.BIG_ENDIAN ? f45866p6 : f45858o6);
        cVar.a(this.f45960h);
        cVar.f(42);
        cVar.e(8L);
        int i16 = 0;
        while (i16 < f45771d7.length) {
            if (this.f45958f[i16].isEmpty()) {
                j10 = j11;
            } else {
                cVar.f(this.f45958f[i16].size());
                int size2 = (this.f45958f[i16].size() * 12) + iArr[i16] + 2 + 4;
                for (Map.Entry<String, d> entry2 : this.f45958f[i16].entrySet()) {
                    int i17 = f45795g7[i16].get(entry2.getKey()).f45990a;
                    d value = entry2.getValue();
                    int iS2 = value.s();
                    cVar.f(i17);
                    cVar.f(value.f45986a);
                    cVar.c(value.f45987b);
                    if (iS2 > 4) {
                        cVar.e(size2);
                        size2 += iS2;
                    } else {
                        cVar.write(value.f45989d);
                        if (iS2 < 4) {
                            while (iS2 < 4) {
                                cVar.b(0);
                                iS2++;
                            }
                        }
                    }
                }
                if (i16 != 0 || this.f45958f[4].isEmpty()) {
                    j10 = 0;
                    cVar.e(0L);
                } else {
                    cVar.e(iArr[4]);
                    j10 = 0;
                }
                Iterator<Map.Entry<String, d>> it2 = this.f45958f[i16].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().f45989d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
            i16++;
            j11 = j10;
        }
        if (this.f45961i) {
            cVar.write(G());
        }
        if (this.f45956d == 14 && size % 2 == 1) {
            cVar.b(0);
        }
        cVar.a(ByteOrder.BIG_ENDIAN);
        return size;
    }

    private void I(C0399b c0399b) throws Throwable {
        if (f45917w) {
            Objects.toString(c0399b);
        }
        c0399b.d(ByteOrder.LITTLE_ENDIAN);
        c0399b.e(Y5.length);
        int i10 = c0399b.readInt() + 8;
        byte[] bArr = Z5;
        c0399b.e(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                c0399b.readFully(bArr2);
                int i11 = c0399b.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f45754b6, bArr2)) {
                    byte[] bArr3 = new byte[i11];
                    c0399b.readFully(bArr3);
                    this.f45968p = i12;
                    j0(bArr3, 0);
                    z0(new C0399b(bArr3));
                    return;
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c0399b.e(i11);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private static Pair<Integer, Integer> J(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairJ = J(strArrSplit[0]);
            if (((Integer) pairJ.first).intValue() == 2) {
                return pairJ;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair<Integer, Integer> pairJ2 = J(strArrSplit[i10]);
                int iIntValue = (((Integer) pairJ2.first).equals(pairJ.first) || ((Integer) pairJ2.second).equals(pairJ.first)) ? ((Integer) pairJ.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairJ.second).intValue() == -1 || !(((Integer) pairJ2.first).equals(pairJ.second) || ((Integer) pairJ2.second).equals(pairJ.second))) ? -1 : ((Integer) pairJ.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairJ = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairJ = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairJ;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j10 = Long.parseLong(str);
                    return (j10 < 0 || j10 > okhttp3.internal.ws.g.f115525t) ? j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1) : new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j11 >= 0 && j12 >= 0) {
                    if (j11 <= n3.f6103c && j12 <= n3.f6103c) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    private void K(C0399b c0399b, HashMap map) throws Throwable {
        d dVar = (d) map.get("JPEGInterchangeFormat");
        d dVar2 = (d) map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iP = dVar.p(this.f45960h);
        int iP2 = dVar2.p(this.f45960h);
        if (this.f45956d == 7) {
            iP += this.f45969q;
        }
        if (iP <= 0 || iP2 <= 0) {
            return;
        }
        this.f45961i = true;
        if (this.f45953a == null && this.f45955c == null && this.f45954b == null) {
            byte[] bArr = new byte[iP2];
            c0399b.e(iP);
            c0399b.readFully(bArr);
            this.f45966n = bArr;
        }
        this.f45964l = iP;
        this.f45965m = iP2;
    }

    private void L(C0399b c0399b, HashMap map) throws IOException {
        d dVar = (d) map.get("StripOffsets");
        d dVar2 = (d) map.get("StripByteCounts");
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrD = androidx.exifinterface.media.c.d(dVar.r(this.f45960h));
        long[] jArrD2 = androidx.exifinterface.media.c.d(dVar2.r(this.f45960h));
        if (jArrD == null || jArrD.length == 0 || jArrD2 == null || jArrD2.length == 0 || jArrD.length != jArrD2.length) {
            return;
        }
        long j10 = 0;
        for (long j11 : jArrD2) {
            j10 += j11;
        }
        int i10 = (int) j10;
        byte[] bArr = new byte[i10];
        this.f45963k = true;
        this.f45962j = true;
        this.f45961i = true;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < jArrD.length; i13++) {
            int i14 = (int) jArrD[i13];
            int i15 = (int) jArrD2[i13];
            if (i13 < jArrD.length - 1 && i14 + i15 != jArrD[i13 + 1]) {
                this.f45963k = false;
            }
            int i16 = i14 - i11;
            if (i16 < 0) {
                return;
            }
            try {
                c0399b.e(i16);
                int i17 = i11 + i16;
                byte[] bArr2 = new byte[i15];
                c0399b.readFully(bArr2);
                i11 = i17 + i15;
                System.arraycopy(bArr2, 0, bArr, i12, i15);
                i12 += i15;
            } catch (EOFException unused) {
                return;
            }
        }
        this.f45966n = bArr;
        if (this.f45963k) {
            this.f45964l = (int) jArrD[0];
            this.f45965m = i10;
        }
    }

    private void O(String str) throws Throwable {
        FileInputStream fileInputStream;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.f45955c = null;
        this.f45953a = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (X(fileInputStream.getFD())) {
                this.f45954b = fileInputStream.getFD();
            } else {
                this.f45954b = null;
            }
            e0(fileInputStream);
            androidx.exifinterface.media.c.c(fileInputStream);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            androidx.exifinterface.media.c.c(fileInputStream2);
            throw th;
        }
    }

    private static boolean P(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f45827k7;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i10 = 0;
        while (true) {
            byte[] bArr3 = f45827k7;
            if (i10 >= bArr3.length) {
                return true;
            }
            if (bArr2[i10] != bArr3[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean R(byte[] bArr) throws Throwable {
        C0399b c0399b;
        long j10;
        C0399b c0399b2 = null;
        try {
            c0399b = new C0399b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            long length = c0399b.readInt();
            byte[] bArr2 = new byte[4];
            c0399b.readFully(bArr2);
            if (!Arrays.equals(bArr2, G5)) {
                c0399b.close();
                return false;
            }
            if (length == 1) {
                length = c0399b.readLong();
                j10 = 16;
                if (length < 16) {
                    c0399b.close();
                    return false;
                }
            } else {
                j10 = 8;
            }
            if (length > bArr.length) {
                length = bArr.length;
            }
            long j11 = length - j10;
            if (j11 < 8) {
                c0399b.close();
                return false;
            }
            byte[] bArr3 = new byte[4];
            boolean z10 = false;
            boolean z11 = false;
            for (long j12 = 0; j12 < j11 / 4; j12++) {
                try {
                    c0399b.readFully(bArr3);
                    if (j12 != 1) {
                        if (Arrays.equals(bArr3, H5)) {
                            z10 = true;
                        } else if (Arrays.equals(bArr3, I5)) {
                            z11 = true;
                        }
                        if (z10 && z11) {
                            c0399b.close();
                            return true;
                        }
                    }
                } catch (EOFException unused2) {
                    c0399b.close();
                }
            }
            c0399b.close();
            return false;
        } catch (Exception unused3) {
            c0399b2 = c0399b;
            if (c0399b2 != null) {
                c0399b2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            c0399b2 = c0399b;
            if (c0399b2 != null) {
                c0399b2.close();
            }
            throw th;
        }
        return false;
    }

    private static boolean S(byte[] bArr) throws IOException {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = D5;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean T(byte[] bArr) throws Throwable {
        C0399b c0399b = null;
        try {
            C0399b c0399b2 = new C0399b(bArr);
            try {
                ByteOrder byteOrderI0 = i0(c0399b2);
                this.f45960h = byteOrderI0;
                c0399b2.d(byteOrderI0);
                short s10 = c0399b2.readShort();
                boolean z10 = s10 == 20306 || s10 == 21330;
                c0399b2.close();
                return z10;
            } catch (Exception unused) {
                c0399b = c0399b2;
                if (c0399b != null) {
                    c0399b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                c0399b = c0399b2;
                if (c0399b != null) {
                    c0399b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean U(byte[] bArr) throws IOException {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = S5;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean V(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    private boolean W(byte[] bArr) throws Throwable {
        C0399b c0399b = null;
        try {
            C0399b c0399b2 = new C0399b(bArr);
            try {
                ByteOrder byteOrderI0 = i0(c0399b2);
                this.f45960h = byteOrderI0;
                c0399b2.d(byteOrderI0);
                boolean z10 = c0399b2.readShort() == 85;
                c0399b2.close();
                return z10;
            } catch (Exception unused) {
                c0399b = c0399b2;
                if (c0399b != null) {
                    c0399b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                c0399b = c0399b2;
                if (c0399b != null) {
                    c0399b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean X(FileDescriptor fileDescriptor) {
        try {
            c.a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean Y(HashMap map) throws Throwable {
        d dVar;
        d dVar2 = (d) map.get("BitsPerSample");
        if (dVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) dVar2.r(this.f45960h);
        int[] iArr2 = f45881r5;
        if (!Arrays.equals(iArr2, iArr)) {
            if (this.f45956d != 3 || (dVar = (d) map.get("PhotometricInterpretation")) == null) {
                return false;
            }
            int iP = dVar.p(this.f45960h);
            if ((iP != 1 || !Arrays.equals(iArr, f45897t5)) && (iP != 6 || !Arrays.equals(iArr, iArr2))) {
                return false;
            }
        }
        return true;
    }

    private static boolean Z(int i10) {
        return i10 == 4 || i10 == 13 || i10 == 14;
    }

    private void a() {
        String strI = i("DateTimeOriginal");
        if (strI != null && i("DateTime") == null) {
            this.f45958f[0].put("DateTime", d.h(strI));
        }
        if (i("ImageWidth") == null) {
            this.f45958f[0].put("ImageWidth", d.i(0L, this.f45960h));
        }
        if (i("ImageLength") == null) {
            this.f45958f[0].put("ImageLength", d.i(0L, this.f45960h));
        }
        if (i("Orientation") == null) {
            this.f45958f[0].put("Orientation", d.i(0L, this.f45960h));
        }
        if (i("LightSource") == null) {
            this.f45958f[1].put("LightSource", d.i(0L, this.f45960h));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean a0(@o0 String str) {
        if (str == null) {
            throw new NullPointerException("mimeType shouldn't be null");
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        byte b10 = -1;
        switch (lowerCase.hashCode()) {
            case -1875291391:
                if (lowerCase.equals("image/x-fuji-raf")) {
                    b10 = 0;
                }
                break;
            case -1635437028:
                if (lowerCase.equals("image/x-samsung-srw")) {
                    b10 = 1;
                }
                break;
            case -1594371159:
                if (lowerCase.equals("image/x-sony-arw")) {
                    b10 = 2;
                }
                break;
            case -1487464693:
                if (lowerCase.equals("image/heic")) {
                    b10 = 3;
                }
                break;
            case -1487464690:
                if (lowerCase.equals("image/heif")) {
                    b10 = 4;
                }
                break;
            case -1487394660:
                if (lowerCase.equals("image/jpeg")) {
                    b10 = 5;
                }
                break;
            case -1487018032:
                if (lowerCase.equals("image/webp")) {
                    b10 = 6;
                }
                break;
            case -1423313290:
                if (lowerCase.equals("image/x-adobe-dng")) {
                    b10 = 7;
                }
                break;
            case -985160897:
                if (lowerCase.equals("image/x-panasonic-rw2")) {
                    b10 = 8;
                }
                break;
            case -879258763:
                if (lowerCase.equals("image/png")) {
                    b10 = 9;
                }
                break;
            case -332763809:
                if (lowerCase.equals("image/x-pentax-pef")) {
                    b10 = 10;
                }
                break;
            case 1378106698:
                if (lowerCase.equals("image/x-olympus-orf")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case 2099152104:
                if (lowerCase.equals("image/x-nikon-nef")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 2099152524:
                if (lowerCase.equals("image/x-nikon-nrw")) {
                    b10 = 13;
                }
                break;
            case 2111234748:
                if (lowerCase.equals("image/x-canon-cr2")) {
                    b10 = com.google.common.base.c.f81825p;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return true;
            default:
                return false;
        }
    }

    private String b(double d10) {
        long j10 = (long) d10;
        double d11 = d10 - j10;
        long j11 = (long) (d11 * 60.0d);
        long jRound = Math.round((d11 - (j11 / 60.0d)) * 3600.0d * 1.0E7d);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j10);
        sb2.append("/1,");
        sb2.append(j11);
        return androidx.exifinterface.media.a.a(sb2, "/1,", jRound, "/10000000");
    }

    private boolean b0(HashMap map) throws IOException {
        d dVar = (d) map.get("ImageLength");
        d dVar2 = (d) map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.p(this.f45960h) <= 512 && dVar2.p(this.f45960h) <= 512;
    }

    private static double c(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d10 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d11 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d12 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d11 / 60.0d) + d10;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d12;
            }
            return -d12;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private void d(C0399b c0399b, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            c0399b.readFully(bArr3);
            e(c0399b, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private boolean d0(byte[] bArr) throws IOException {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = Y5;
            if (i10 >= bArr2.length) {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = Z5;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[Y5.length + i11 + 4] != bArr3[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    private void e(C0399b c0399b, c cVar, byte[] bArr) throws IOException {
        int i10 = c0399b.readInt();
        cVar.write(bArr);
        cVar.c(i10);
        if (i10 % 2 == 1) {
            i10++;
        }
        androidx.exifinterface.media.c.f(c0399b, cVar, i10);
    }

    private void e0(@o0 InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i10 = 0; i10 < f45771d7.length; i10++) {
            try {
                try {
                    this.f45958f[i10] = new HashMap<>();
                } catch (IOException | UnsupportedOperationException unused) {
                    boolean z10 = f45917w;
                    a();
                    if (z10) {
                        h0();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                a();
                if (f45917w) {
                    h0();
                }
                throw th;
            }
        }
        if (!this.f45957e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f45956d = w(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (A0(this.f45956d)) {
            i iVar = new i(inputStream);
            if (this.f45957e) {
                D(iVar);
            } else {
                int i11 = this.f45956d;
                if (i11 == 12) {
                    s(iVar);
                } else if (i11 == 7) {
                    x(iVar);
                } else if (i11 == 10) {
                    C(iVar);
                } else {
                    A(iVar);
                }
            }
            iVar.f(this.f45968p);
            z0(iVar);
        } else {
            C0399b c0399b = new C0399b(inputStream);
            int i12 = this.f45956d;
            if (i12 == 4) {
                t(c0399b, 0, 0);
            } else if (i12 == 13) {
                y(c0399b);
            } else if (i12 == 9) {
                z(c0399b);
            } else if (i12 == 14) {
                I(c0399b);
            }
        }
        a();
        if (f45917w) {
            h0();
        }
    }

    private static Long f0(@q0 String str, @q0 String str2, @q0 String str3) {
        if (str != null && U7.matcher(str).matches()) {
            ParsePosition parsePosition = new ParsePosition(0);
            try {
                Date date = f45842m6.parse(str, parsePosition);
                if (date == null && (date = f45850n6.parse(str, parsePosition)) == null) {
                    return null;
                }
                long time = date.getTime();
                if (str3 != null) {
                    int i10 = 1;
                    String strSubstring = str3.substring(0, 1);
                    int i11 = Integer.parseInt(str3.substring(1, 3));
                    int i12 = Integer.parseInt(str3.substring(4, 6));
                    if (("+".equals(strSubstring) || "-".equals(strSubstring)) && ":".equals(str3.substring(3, 4)) && i11 <= 14) {
                        int i13 = ((i11 * 60) + i12) * 60000;
                        if (!"-".equals(strSubstring)) {
                            i10 = -1;
                        }
                        time += (long) (i13 * i10);
                    }
                }
                if (str2 != null) {
                    time += androidx.exifinterface.media.c.g(str2);
                }
                return Long.valueOf(time);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    private void g0(C0399b c0399b) throws IOException {
        ByteOrder byteOrderI0 = i0(c0399b);
        this.f45960h = byteOrderI0;
        c0399b.d(byteOrderI0);
        int unsignedShort = c0399b.readUnsignedShort();
        int i10 = this.f45956d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException(androidx.camera.core.processing.util.d.a(unsignedShort, new StringBuilder("Invalid start code: ")));
        }
        int i11 = c0399b.readInt();
        if (i11 < 8) {
            throw new IOException(android.support.v4.media.a.a("Invalid first Ifd offset: ", i11));
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            c0399b.e(i12);
        }
    }

    private void h0() throws Throwable {
        int i10 = 0;
        while (true) {
            HashMap<String, d>[] mapArr = this.f45958f;
            if (i10 >= mapArr.length) {
                return;
            }
            mapArr[i10].size();
            for (Map.Entry<String, d> entry : this.f45958f[i10].entrySet()) {
                d value = entry.getValue();
                entry.getKey();
                value.toString();
                value.q(this.f45960h);
            }
            i10++;
        }
    }

    private ByteOrder i0(C0399b c0399b) throws IOException {
        short s10 = c0399b.readShort();
        if (s10 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException(androidx.camera.core.processing.util.d.a(s10, new StringBuilder("Invalid byte order: ")));
    }

    private void j0(byte[] bArr, int i10) throws IOException {
        i iVar = new i(bArr);
        g0(iVar);
        k0(iVar, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void k0(i iVar, int i10) throws IOException {
        short s10;
        long j10;
        int i11;
        long j11;
        boolean z10;
        short s11;
        boolean z11;
        int i12;
        int unsignedShort;
        long jC;
        int i13 = i10;
        this.f45959g.add(Integer.valueOf(iVar.b()));
        short s12 = iVar.readShort();
        if (s12 <= 0) {
            return;
        }
        short s13 = 0;
        while (s13 < s12) {
            int unsignedShort2 = iVar.readUnsignedShort();
            int unsignedShort3 = iVar.readUnsignedShort();
            int i14 = iVar.readInt();
            long jB = ((long) iVar.b()) + 4;
            f fVar = f45787f7[i13].get(Integer.valueOf(unsignedShort2));
            boolean z12 = f45917w;
            if (z12) {
                j10 = 4;
                i11 = 4;
                s10 = s12;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i13), Integer.valueOf(unsignedShort2), fVar != null ? fVar.f45991b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i14));
            } else {
                s10 = s12;
                j10 = 4;
                i11 = 4;
            }
            if (fVar != null && unsignedShort3 > 0) {
                int[] iArr = H6;
                if (unsignedShort3 >= iArr.length) {
                    j11 = 0;
                } else if (fVar.a(unsignedShort3)) {
                    if (unsignedShort3 == 7) {
                        unsignedShort3 = fVar.f45992c;
                    }
                    j11 = ((long) i14) * ((long) iArr[unsignedShort3]);
                    z10 = j11 >= 0 && j11 <= n3.f6103c;
                } else {
                    if (z12) {
                        String str = G6[unsignedShort3];
                    }
                    j11 = 0;
                }
            }
            if (z10) {
                if (j11 > j10) {
                    int i15 = iVar.readInt();
                    s11 = s13;
                    if (this.f45956d != 7) {
                        z11 = z12;
                        i12 = unsignedShort2;
                        iVar.f(i15);
                    } else {
                        if ("MakerNote".equals(fVar.f45991b)) {
                            this.f45969q = i15;
                        } else {
                            if (i13 == 6 && "ThumbnailImage".equals(fVar.f45991b)) {
                                this.f45970r = i15;
                                this.f45971s = i14;
                                d dVarM = d.m(6, this.f45960h);
                                z11 = z12;
                                d dVarI = d.i(this.f45970r, this.f45960h);
                                i12 = unsignedShort2;
                                d dVarI2 = d.i(this.f45971s, this.f45960h);
                                this.f45958f[i11].put("Compression", dVarM);
                                this.f45958f[i11].put("JPEGInterchangeFormat", dVarI);
                                this.f45958f[i11].put("JPEGInterchangeFormatLength", dVarI2);
                            }
                            iVar.f(i15);
                        }
                        z11 = z12;
                        i12 = unsignedShort2;
                        iVar.f(i15);
                    }
                } else {
                    s11 = s13;
                    z11 = z12;
                    i12 = unsignedShort2;
                }
                Integer num = f45811i7.get(Integer.valueOf(i12));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i11) {
                            jC = iVar.c();
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = iVar.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = iVar.readInt();
                        } else {
                            jC = -1;
                        }
                        if (z11) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(jC), fVar.f45991b);
                        }
                        if (jC > 0 && ((iVar.a() == -1 || jC < iVar.a()) && !this.f45959g.contains(Integer.valueOf((int) jC)))) {
                            iVar.f(jC);
                            k0(iVar, num.intValue());
                        }
                        iVar.f(jB);
                    } else {
                        unsignedShort = iVar.readUnsignedShort();
                    }
                    jC = unsignedShort;
                    if (z11) {
                    }
                    if (jC > 0) {
                        iVar.f(jC);
                        k0(iVar, num.intValue());
                    }
                    iVar.f(jB);
                } else {
                    int iB = iVar.b() + this.f45968p;
                    byte[] bArr = new byte[(int) j11];
                    iVar.readFully(bArr);
                    d dVar = new d(unsignedShort3, i14, iB, bArr);
                    this.f45958f[i10].put(fVar.f45991b, dVar);
                    if ("DNGVersion".equals(fVar.f45991b)) {
                        this.f45956d = 3;
                    }
                    if ((("Make".equals(fVar.f45991b) || "Model".equals(fVar.f45991b)) && dVar.q(this.f45960h).contains("PENTAX")) || ("Compression".equals(fVar.f45991b) && dVar.p(this.f45960h) == 65535)) {
                        this.f45956d = 8;
                    }
                    if (iVar.b() != jB) {
                        iVar.f(jB);
                    }
                }
            } else {
                iVar.f(jB);
                s11 = s13;
            }
            s13 = (short) (s11 + 1);
            i13 = i10;
            s12 = s10;
        }
        int i16 = iVar.readInt();
        if (f45917w) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i16));
        }
        long j12 = i16;
        if (j12 <= 0 || this.f45959g.contains(Integer.valueOf(i16))) {
            return;
        }
        iVar.f(j12);
        if (this.f45958f[4].isEmpty()) {
            k0(iVar, 4);
        } else if (this.f45958f[5].isEmpty()) {
            k0(iVar, 5);
        }
    }

    private void l0(String str) {
        for (int i10 = 0; i10 < f45771d7.length; i10++) {
            this.f45958f[i10].remove(str);
        }
    }

    private void m0(int i10, String str, String str2) {
        if (this.f45958f[i10].isEmpty() || this.f45958f[i10].get(str) == null) {
            return;
        }
        HashMap<String, d> map = this.f45958f[i10];
        map.put(str2, map.get(str));
        this.f45958f[i10].remove(str);
    }

    private void o0(i iVar, int i10) throws Throwable {
        d dVar = this.f45958f[i10].get("ImageLength");
        d dVar2 = this.f45958f[i10].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f45958f[i10].get("JPEGInterchangeFormat");
            d dVar4 = this.f45958f[i10].get("JPEGInterchangeFormatLength");
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int iP = dVar3.p(this.f45960h);
            int iP2 = dVar3.p(this.f45960h);
            iVar.f(iP);
            byte[] bArr = new byte[iP2];
            iVar.readFully(bArr);
            t(new C0399b(bArr), iP, i10);
        }
    }

    @q0
    private d q(@o0 String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < f45771d7.length; i10++) {
            d dVar = this.f45958f[i10].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    private void r0(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (f45917w) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        C0399b c0399b = new C0399b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (c0399b.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-1);
        if (c0399b.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-40);
        d dVarRemove = (i("Xmp") == null || !this.f45973u) ? null : this.f45958f[0].remove("Xmp");
        cVar.b(-1);
        cVar.b(-31);
        E0(cVar);
        if (dVarRemove != null) {
            this.f45958f[0].put("Xmp", dVarRemove);
        }
        byte[] bArr = new byte[4096];
        while (c0399b.readByte() == -1) {
            byte b10 = c0399b.readByte();
            if (b10 == -39 || b10 == -38) {
                cVar.b(-1);
                cVar.b(b10);
                androidx.exifinterface.media.c.e(c0399b, cVar);
                return;
            }
            if (b10 != -31) {
                cVar.b(-1);
                cVar.b(b10);
                int unsignedShort = c0399b.readUnsignedShort();
                cVar.f(unsignedShort);
                int i10 = unsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int i11 = c0399b.read(bArr, 0, Math.min(i10, 4096));
                    if (i11 >= 0) {
                        cVar.write(bArr, 0, i11);
                        i10 -= i11;
                    }
                }
            } else {
                int unsignedShort2 = c0399b.readUnsignedShort();
                int i12 = unsignedShort2 - 2;
                if (i12 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i12 >= 6) {
                    c0399b.readFully(bArr2);
                    if (Arrays.equals(bArr2, f45827k7)) {
                        c0399b.e(unsignedShort2 - 8);
                    }
                }
                cVar.b(-1);
                cVar.b(b10);
                cVar.f(unsignedShort2);
                if (i12 >= 6) {
                    i12 = unsignedShort2 - 8;
                    cVar.write(bArr2);
                }
                while (i12 > 0) {
                    int i13 = c0399b.read(bArr, 0, Math.min(i12, 4096));
                    if (i13 >= 0) {
                        cVar.write(bArr, 0, i13);
                        i12 -= i13;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    private void s(i iVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                c.b.a(mediaMetadataRetriever, new a(iVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f45958f[0].put("ImageWidth", d.m(Integer.parseInt(strExtractMetadata), this.f45960h));
                }
                if (strExtractMetadata2 != null) {
                    this.f45958f[0].put("ImageLength", d.m(Integer.parseInt(strExtractMetadata2), this.f45960h));
                }
                if (strExtractMetadata3 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata3);
                    this.f45958f[0].put("Orientation", d.m(i10 != 90 ? i10 != 180 ? i10 != 270 ? 1 : 8 : 3 : 6, this.f45960h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata4);
                    int i12 = Integer.parseInt(strExtractMetadata5);
                    if (i12 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    iVar.f(i11);
                    byte[] bArr = new byte[6];
                    iVar.readFully(bArr);
                    int i13 = i11 + 6;
                    int i14 = i12 - 6;
                    if (!Arrays.equals(bArr, f45827k7)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i14];
                    iVar.readFully(bArr2);
                    this.f45968p = i13;
                    j0(bArr2, 0);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    private void s0(InputStream inputStream, OutputStream outputStream) throws Throwable {
        if (f45917w) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        C0399b c0399b = new C0399b(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(outputStream, byteOrder);
        androidx.exifinterface.media.c.f(c0399b, cVar, S5.length);
        if (this.f45968p == 0) {
            int i10 = c0399b.readInt();
            cVar.c(i10);
            androidx.exifinterface.media.c.f(c0399b, cVar, i10 + 8);
        } else {
            androidx.exifinterface.media.c.f(c0399b, cVar, (r2 - r7.length) - 8);
            c0399b.e(c0399b.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                E0(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.f45983a).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.c((int) crc32.getValue());
                androidx.exifinterface.media.c.c(byteArrayOutputStream2);
                androidx.exifinterface.media.c.e(c0399b, cVar);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                androidx.exifinterface.media.c.c(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private void t(androidx.exifinterface.media.b.C0399b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.b.t(androidx.exifinterface.media.b$b, int, int):void");
    }

    private void t0(InputStream inputStream, OutputStream outputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        char c10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        if (f45917w) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        C0399b c0399b = new C0399b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = Y5;
        androidx.exifinterface.media.c.f(c0399b, cVar, bArr.length);
        byte[] bArr2 = Z5;
        c0399b.e(bArr2.length + 4);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            c cVar2 = new c(byteArrayOutputStream, byteOrder);
            int i13 = this.f45968p;
            if (i13 != 0) {
                androidx.exifinterface.media.c.f(c0399b, cVar2, (i13 - ((bArr.length + 4) + bArr2.length)) - 8);
                c0399b.e(4);
                int i14 = c0399b.readInt();
                if (i14 % 2 != 0) {
                    i14++;
                }
                c0399b.e(i14);
                E0(cVar2);
            } else {
                byte[] bArr3 = new byte[4];
                c0399b.readFully(bArr3);
                byte[] bArr4 = f45778e6;
                boolean z11 = true;
                if (Arrays.equals(bArr3, bArr4)) {
                    int i15 = c0399b.readInt();
                    byte[] bArr5 = new byte[i15 % 2 == 1 ? i15 + 1 : i15];
                    c0399b.readFully(bArr5);
                    byte b10 = (byte) (8 | bArr5[0]);
                    bArr5[0] = b10;
                    boolean z12 = ((b10 >> 1) & 1) == 1;
                    cVar2.write(bArr4);
                    cVar2.c(i15);
                    cVar2.write(bArr5);
                    if (z12) {
                        d(c0399b, cVar2, f45802h6, null);
                        while (true) {
                            byte[] bArr6 = new byte[4];
                            try {
                                c0399b.readFully(bArr6);
                                z10 = !Arrays.equals(bArr6, f45810i6);
                            } catch (EOFException unused) {
                                z10 = true;
                            }
                            if (z10) {
                                break;
                            } else {
                                e(c0399b, cVar2, bArr6);
                            }
                        }
                        E0(cVar2);
                    } else {
                        d(c0399b, cVar2, f45794g6, f45786f6);
                        E0(cVar2);
                    }
                } else {
                    byte[] bArr7 = f45794g6;
                    if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, f45786f6)) {
                        int i16 = c0399b.readInt();
                        int i17 = i16 % 2 == 1 ? i16 + 1 : i16;
                        byte[] bArr8 = new byte[3];
                        if (Arrays.equals(bArr3, bArr7)) {
                            c0399b.readFully(bArr8);
                            byte[] bArr9 = new byte[3];
                            c0399b.readFully(bArr9);
                            if (!Arrays.equals(f45762c6, bArr9)) {
                                throw new IOException("Error checking VP8 signature");
                            }
                            int i18 = c0399b.readInt();
                            i12 = (i18 << 2) >> 18;
                            i17 -= 10;
                            c10 = '\b';
                            i10 = (i18 << 18) >> 18;
                            i11 = i18;
                            z11 = false;
                        } else if (!Arrays.equals(bArr3, f45786f6)) {
                            c10 = '\b';
                            i10 = 0;
                            z11 = false;
                            i11 = 0;
                            i12 = 0;
                        } else {
                            if (c0399b.readByte() != 47) {
                                throw new IOException("Error checking VP8L signature");
                            }
                            i11 = c0399b.readInt();
                            c10 = '\b';
                            i10 = (i11 & 16383) + 1;
                            i12 = ((i11 & 268419072) >>> 14) + 1;
                            if ((i11 & 268435456) == 0) {
                                z11 = false;
                            }
                            i17 -= 5;
                        }
                        cVar2.write(bArr4);
                        cVar2.c(10);
                        byte[] bArr10 = new byte[10];
                        if (z11) {
                            bArr10[0] = (byte) (bArr10[0] | com.google.common.base.c.f81827r);
                        }
                        bArr10[0] = (byte) (bArr10[0] | 8);
                        int i19 = i10 - 1;
                        int i20 = i12 - 1;
                        bArr10[4] = (byte) i19;
                        bArr10[5] = (byte) (i19 >> 8);
                        bArr10[6] = (byte) (i19 >> 16);
                        bArr10[7] = (byte) i20;
                        bArr10[c10] = (byte) (i20 >> 8);
                        bArr10[9] = (byte) (i20 >> 16);
                        cVar2.write(bArr10);
                        cVar2.write(bArr3);
                        cVar2.c(i16);
                        if (Arrays.equals(bArr3, bArr7)) {
                            cVar2.write(bArr8);
                            cVar2.write(f45762c6);
                            cVar2.c(i11);
                        } else if (Arrays.equals(bArr3, f45786f6)) {
                            cVar2.write(47);
                            cVar2.c(i11);
                        }
                        androidx.exifinterface.media.c.f(c0399b, cVar2, i17);
                        E0(cVar2);
                    }
                }
            }
            androidx.exifinterface.media.c.e(c0399b, cVar2);
            int size = byteArrayOutputStream.size();
            byte[] bArr11 = Z5;
            cVar.c(size + bArr11.length);
            cVar.write(bArr11);
            byteArrayOutputStream.writeTo(cVar);
            androidx.exifinterface.media.c.c(byteArrayOutputStream);
        } catch (Exception e11) {
            e = e11;
            throw new IOException("Failed to save WebP file", e);
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            androidx.exifinterface.media.c.c(byteArrayOutputStream2);
            throw th;
        }
    }

    private int w(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (S(bArr)) {
            return 4;
        }
        if (V(bArr)) {
            return 9;
        }
        if (R(bArr)) {
            return 12;
        }
        if (T(bArr)) {
            return 7;
        }
        if (W(bArr)) {
            return 10;
        }
        if (U(bArr)) {
            return 13;
        }
        return d0(bArr) ? 14 : 0;
    }

    private void x(i iVar) throws Throwable {
        int i10;
        int i11;
        A(iVar);
        d dVar = this.f45958f[1].get("MakerNote");
        if (dVar != null) {
            i iVar2 = new i(dVar.f45989d);
            iVar2.d(this.f45960h);
            byte[] bArr = L5;
            byte[] bArr2 = new byte[bArr.length];
            iVar2.readFully(bArr2);
            iVar2.f(0L);
            byte[] bArr3 = M5;
            byte[] bArr4 = new byte[bArr3.length];
            iVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                iVar2.f(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                iVar2.f(12L);
            }
            k0(iVar2, 6);
            d dVar2 = this.f45958f[7].get("PreviewImageStart");
            d dVar3 = this.f45958f[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                this.f45958f[5].put("JPEGInterchangeFormat", dVar2);
                this.f45958f[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = this.f45958f[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.r(this.f45960h);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                d dVarM = d.m(i14, this.f45960h);
                d dVarM2 = d.m(i15, this.f45960h);
                this.f45958f[0].put("ImageWidth", dVarM);
                this.f45958f[0].put("ImageLength", dVarM2);
            }
        }
    }

    private void y(C0399b c0399b) throws Throwable {
        if (f45917w) {
            Objects.toString(c0399b);
        }
        c0399b.d(ByteOrder.BIG_ENDIAN);
        byte[] bArr = S5;
        c0399b.e(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i10 = c0399b.readInt();
                byte[] bArr2 = new byte[4];
                c0399b.readFully(bArr2);
                int i11 = length + 8;
                if (i11 == 16 && !Arrays.equals(bArr2, U5)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, V5)) {
                    return;
                }
                if (Arrays.equals(bArr2, T5)) {
                    byte[] bArr3 = new byte[i10];
                    c0399b.readFully(bArr3);
                    int i12 = c0399b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i12) {
                        this.f45968p = i11;
                        j0(bArr3, 0);
                        D0();
                        z0(new C0399b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                }
                int i13 = i10 + 4;
                c0399b.e(i13);
                length = i11 + i13;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void z(C0399b c0399b) throws Throwable {
        if (f45917w) {
            Objects.toString(c0399b);
        }
        c0399b.e(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c0399b.readFully(bArr);
        c0399b.readFully(bArr2);
        c0399b.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        c0399b.e(i10 - c0399b.b());
        c0399b.readFully(bArr4);
        t(new C0399b(bArr4), i10, 5);
        c0399b.e(i12 - c0399b.b());
        c0399b.d(ByteOrder.BIG_ENDIAN);
        int i13 = c0399b.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = c0399b.readUnsignedShort();
            int unsignedShort2 = c0399b.readUnsignedShort();
            if (unsignedShort == O6.f45990a) {
                short s10 = c0399b.readShort();
                short s11 = c0399b.readShort();
                d dVarM = d.m(s10, this.f45960h);
                d dVarM2 = d.m(s11, this.f45960h);
                this.f45958f[0].put("ImageLength", dVarM);
                this.f45958f[0].put("ImageWidth", dVarM2);
                return;
            }
            c0399b.e(unsignedShort2);
        }
    }

    private void z0(C0399b c0399b) throws Throwable {
        HashMap<String, d> map = this.f45958f[4];
        d dVar = map.get("Compression");
        if (dVar == null) {
            this.f45967o = 6;
            K(c0399b, map);
            return;
        }
        int iP = dVar.p(this.f45960h);
        this.f45967o = iP;
        if (iP != 1) {
            if (iP == 6) {
                K(c0399b, map);
                return;
            } else if (iP != 7) {
                return;
            }
        }
        if (Y(map)) {
            L(c0399b, map);
        }
    }

    public int B() {
        switch (l("Orientation", 1)) {
            case 3:
            case 4:
                return w.f117711o3;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    @q0
    public byte[] E() {
        int i10 = this.f45967o;
        if (i10 == 6 || i10 == 7) {
            return G();
        }
        return null;
    }

    @q0
    public Bitmap F() throws Throwable {
        if (!this.f45961i) {
            return null;
        }
        if (this.f45966n == null) {
            this.f45966n = G();
        }
        int i10 = this.f45967o;
        if (i10 == 6 || i10 == 7) {
            return BitmapFactory.decodeByteArray(this.f45966n, 0, this.f45965m);
        }
        if (i10 == 1) {
            int length = this.f45966n.length / 3;
            int[] iArr = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                byte[] bArr = this.f45966n;
                int i12 = i11 * 3;
                iArr[i11] = (bArr[i12] << com.google.common.base.c.f81827r) + (bArr[i12 + 1] << 8) + bArr[i12 + 2];
            }
            d dVar = this.f45958f[4].get("ThumbnailImageLength");
            d dVar2 = this.f45958f[4].get("ThumbnailImageWidth");
            if (dVar != null && dVar2 != null) {
                return Bitmap.createBitmap(iArr, dVar2.p(this.f45960h), dVar.p(this.f45960h), Bitmap.Config.ARGB_8888);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[SYNTHETIC] */
    @q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] G() throws Throwable {
        Throwable th;
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Throwable th2;
        InputStream inputStream = null;
        if (this.f45961i) {
            byte[] bArr = this.f45966n;
            if (bArr != null) {
                return bArr;
            }
            try {
                fileInputStream = this.f45955c;
            } catch (Exception unused) {
                fileInputStream = null;
                fileDescriptor = null;
            } catch (Throwable th3) {
                th = th3;
                fileDescriptor = null;
            }
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        androidx.exifinterface.media.c.c(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                    try {
                        C0399b c0399b = new C0399b(fileInputStream);
                        c0399b.e(this.f45964l + this.f45968p);
                        byte[] bArr2 = new byte[this.f45965m];
                        c0399b.readFully(bArr2);
                        this.f45966n = bArr2;
                        androidx.exifinterface.media.c.c(fileInputStream);
                        if (fileDescriptor != null) {
                            androidx.exifinterface.media.c.b(fileDescriptor);
                        }
                        return bArr2;
                    } catch (Exception unused2) {
                    } catch (Throwable th4) {
                        th2 = th4;
                        inputStream = fileInputStream;
                        th = th2;
                        androidx.exifinterface.media.c.c(inputStream);
                        if (fileDescriptor == null) {
                            throw th;
                        }
                        androidx.exifinterface.media.c.b(fileDescriptor);
                        throw th;
                    }
                } catch (Exception unused3) {
                    fileDescriptor = null;
                } catch (Throwable th5) {
                    inputStream = fileInputStream;
                    th = th5;
                    fileDescriptor = null;
                    androidx.exifinterface.media.c.c(inputStream);
                    if (fileDescriptor == null) {
                    }
                }
                androidx.exifinterface.media.c.c(fileInputStream);
                if (fileDescriptor != null) {
                    androidx.exifinterface.media.c.b(fileDescriptor);
                }
            } else {
                if (this.f45953a != null) {
                    fileInputStream = new FileInputStream(this.f45953a);
                    fileDescriptor = null;
                    C0399b c0399b2 = new C0399b(fileInputStream);
                    c0399b2.e(this.f45964l + this.f45968p);
                    byte[] bArr22 = new byte[this.f45965m];
                    c0399b2.readFully(bArr22);
                    this.f45966n = bArr22;
                    androidx.exifinterface.media.c.c(fileInputStream);
                    if (fileDescriptor != null) {
                    }
                    return bArr22;
                }
                FileDescriptor fileDescriptorB = c.a.b(this.f45954b);
                try {
                    c.a.c(fileDescriptorB, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorB;
                    fileInputStream = new FileInputStream(fileDescriptorB);
                    C0399b c0399b22 = new C0399b(fileInputStream);
                    c0399b22.e(this.f45964l + this.f45968p);
                    byte[] bArr222 = new byte[this.f45965m];
                    c0399b22.readFully(bArr222);
                    this.f45966n = bArr222;
                    androidx.exifinterface.media.c.c(fileInputStream);
                    if (fileDescriptor != null) {
                    }
                    return bArr222;
                } catch (Exception unused4) {
                    fileDescriptor = fileDescriptorB;
                    fileInputStream = null;
                } catch (Throwable th6) {
                    th2 = th6;
                    fileDescriptor = fileDescriptorB;
                    th = th2;
                    androidx.exifinterface.media.c.c(inputStream);
                    if (fileDescriptor == null) {
                    }
                }
            }
        }
        return null;
    }

    @q0
    public long[] H() {
        if (this.f45972t) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        if (!this.f45961i) {
            return null;
        }
        if (!this.f45962j || this.f45963k) {
            return new long[]{this.f45964l + this.f45968p, this.f45965m};
        }
        return null;
    }

    public boolean M(@o0 String str) {
        return q(str) != null;
    }

    public boolean N() {
        return this.f45961i;
    }

    public boolean Q() {
        int iL = l("Orientation", 1);
        return iL == 2 || iL == 7 || iL == 4 || iL == 5;
    }

    public boolean c0() {
        if (!this.f45961i) {
            return false;
        }
        int i10 = this.f45967o;
        return i10 == 6 || i10 == 7;
    }

    public void f() {
        int i10 = 1;
        switch (l("Orientation", 1)) {
            case 1:
                i10 = 2;
                break;
            case 2:
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 3;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 5;
                break;
            case 7:
                i10 = 8;
                break;
            case 8:
                i10 = 7;
                break;
            default:
                i10 = 0;
                break;
        }
        v0("Orientation", Integer.toString(i10));
    }

    public void g() {
        int i10 = 1;
        switch (l("Orientation", 1)) {
            case 1:
                i10 = 4;
                break;
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                break;
            case 5:
                i10 = 8;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 6;
                break;
            case 8:
                i10 = 5;
                break;
            default:
                i10 = 0;
                break;
        }
        v0("Orientation", Integer.toString(i10));
    }

    public double h(double d10) {
        double dK = k("GPSAltitude", -1.0d);
        int iL = l("GPSAltitudeRef", -1);
        if (dK < 0.0d || iL < 0) {
            return d10;
        }
        return dK * ((double) (iL != 1 ? 1 : -1));
    }

    @q0
    public String i(@o0 String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarQ = q(str);
        if (dVarQ != null) {
            if (!f45803h7.contains(str)) {
                return dVarQ.q(this.f45960h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = dVarQ.f45986a;
                if (i10 == 5 || i10 == 10) {
                    h[] hVarArr = (h[]) dVarQ.r(this.f45960h);
                    if (hVarArr == null || hVarArr.length != 3) {
                        Arrays.toString(hVarArr);
                        return null;
                    }
                    h hVar = hVarArr[0];
                    Integer numValueOf = Integer.valueOf((int) (hVar.f45994a / hVar.f45995b));
                    h hVar2 = hVarArr[1];
                    Integer numValueOf2 = Integer.valueOf((int) (hVar2.f45994a / hVar2.f45995b));
                    h hVar3 = hVarArr[2];
                    return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (hVar3.f45994a / hVar3.f45995b)));
                }
            } else {
                try {
                    return Double.toString(dVarQ.o(this.f45960h));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    @q0
    public byte[] j(@o0 String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarQ = q(str);
        if (dVarQ != null) {
            return dVarQ.f45989d;
        }
        return null;
    }

    public double k(@o0 String str, double d10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarQ = q(str);
        if (dVarQ != null) {
            try {
                return dVarQ.o(this.f45960h);
            } catch (NumberFormatException unused) {
            }
        }
        return d10;
    }

    public int l(@o0 String str, int i10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarQ = q(str);
        if (dVarQ != null) {
            try {
                return dVarQ.p(this.f45960h);
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    @q0
    public long[] m(@o0 String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (this.f45972t) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        d dVarQ = q(str);
        if (dVarQ != null) {
            return new long[]{dVarQ.f45988c, dVarQ.f45989d.length};
        }
        return null;
    }

    @q0
    @c1({c1.a.LIBRARY})
    public Long n() {
        return f0(i("DateTime"), i("SubSecTime"), i("OffsetTime"));
    }

    public void n0() {
        v0("Orientation", Integer.toString(1));
    }

    @q0
    @c1({c1.a.LIBRARY})
    public Long o() {
        return f0(i("DateTimeDigitized"), i("SubSecTimeDigitized"), i("OffsetTimeDigitized"));
    }

    @q0
    @c1({c1.a.LIBRARY})
    public Long p() {
        return f0(i("DateTimeOriginal"), i("SubSecTimeOriginal"), i("OffsetTimeOriginal"));
    }

    public void p0(int i10) {
        if (i10 % 90 != 0) {
            throw new IllegalArgumentException("degree should be a multiple of 90");
        }
        int iL = l("Orientation", 1);
        List<Integer> list = M2;
        if (list.contains(Integer.valueOf(iL))) {
            int iIndexOf = ((i10 / 90) + list.indexOf(Integer.valueOf(iL))) % 4;
            iIntValue = list.get(iIndexOf + (iIndexOf < 0 ? 4 : 0)).intValue();
        } else {
            List<Integer> list2 = N2;
            if (list2.contains(Integer.valueOf(iL))) {
                int iIndexOf2 = ((i10 / 90) + list2.indexOf(Integer.valueOf(iL))) % 4;
                iIntValue = list2.get(iIndexOf2 + (iIndexOf2 < 0 ? 4 : 0)).intValue();
            }
        }
        v0("Orientation", Integer.toString(iIntValue));
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00f3 A[Catch: all -> 0x0103, Exception -> 0x0107, TryCatch #20 {Exception -> 0x0107, all -> 0x0103, blocks: (B:68:0x00ef, B:70:0x00f3, B:78:0x0111, B:77:0x0109), top: B:127:0x00ef }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0109 A[Catch: all -> 0x0103, Exception -> 0x0107, TryCatch #20 {Exception -> 0x0107, all -> 0x0103, blocks: (B:68:0x00ef, B:70:0x00f3, B:78:0x0111, B:77:0x0109), top: B:127:0x00ef }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q0() throws IOException {
        FileOutputStream fileOutputStream;
        File fileCreateTempFile;
        FileInputStream fileInputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        Exception exc;
        OutputStream fileOutputStream2;
        InputStream fileInputStream2;
        Exception e10;
        FileOutputStream fileOutputStream3;
        FileInputStream fileInputStream3;
        if (!Z(this.f45956d)) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (this.f45954b == null && this.f45953a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.f45961i && this.f45962j && !this.f45963k) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        boolean z10 = true;
        this.f45972t = true;
        this.f45966n = E();
        InputStream inputStream = null;
        try {
            fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.f45953a != null) {
                fileInputStream = new FileInputStream(this.f45953a);
            } else {
                c.a.c(this.f45954b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.f45954b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
            } catch (Exception e11) {
                e = e11;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (Exception e12) {
            e = e12;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            androidx.exifinterface.media.c.e(fileInputStream, fileOutputStream);
            androidx.exifinterface.media.c.c(fileInputStream);
            androidx.exifinterface.media.c.c(fileOutputStream);
            boolean z11 = false;
            try {
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                try {
                    fileInputStream3 = new FileInputStream(fileCreateTempFile);
                    try {
                        if (this.f45953a != null) {
                            fileOutputStream2 = new FileOutputStream(this.f45953a);
                        } else {
                            c.a.c(this.f45954b, 0L, OsConstants.SEEK_SET);
                            fileOutputStream2 = new FileOutputStream(this.f45954b);
                        }
                    } catch (Exception e13) {
                        e = e13;
                        bufferedInputStream = null;
                        bufferedOutputStream = null;
                        inputStream = fileInputStream3;
                        exc = e;
                        fileOutputStream2 = bufferedOutputStream;
                        try {
                            fileInputStream2 = new FileInputStream(fileCreateTempFile);
                        } catch (Exception e14) {
                            fileInputStream2 = inputStream;
                            e10 = e14;
                        } catch (Throwable th4) {
                            th = th4;
                            z10 = false;
                            try {
                                androidx.exifinterface.media.c.c(inputStream);
                                androidx.exifinterface.media.c.c(fileOutputStream2);
                                throw th;
                            } catch (Throwable th5) {
                                th = th5;
                                z11 = z10;
                                inputStream = bufferedInputStream;
                                androidx.exifinterface.media.c.c(inputStream);
                                androidx.exifinterface.media.c.c(bufferedOutputStream);
                                if (!z11) {
                                }
                                throw th;
                            }
                        }
                        try {
                            if (this.f45953a != null) {
                                c.a.c(this.f45954b, 0L, OsConstants.SEEK_SET);
                                fileOutputStream3 = new FileOutputStream(this.f45954b);
                            } else {
                                fileOutputStream3 = new FileOutputStream(this.f45953a);
                            }
                            fileOutputStream2 = fileOutputStream3;
                            androidx.exifinterface.media.c.e(fileInputStream2, fileOutputStream2);
                            androidx.exifinterface.media.c.c(fileInputStream2);
                            androidx.exifinterface.media.c.c(fileOutputStream2);
                            throw new IOException("Failed to save new file", exc);
                        } catch (Exception e15) {
                            e10 = e15;
                            try {
                                throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e10);
                            } catch (Throwable th6) {
                                th = th6;
                                inputStream = fileInputStream2;
                                androidx.exifinterface.media.c.c(inputStream);
                                androidx.exifinterface.media.c.c(fileOutputStream2);
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            z10 = false;
                            inputStream = fileInputStream2;
                            androidx.exifinterface.media.c.c(inputStream);
                            androidx.exifinterface.media.c.c(fileOutputStream2);
                            throw th;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    bufferedOutputStream = null;
                    androidx.exifinterface.media.c.c(inputStream);
                    androidx.exifinterface.media.c.c(bufferedOutputStream);
                    if (!z11) {
                        fileCreateTempFile.delete();
                    }
                    throw th;
                }
                try {
                    bufferedInputStream = new BufferedInputStream(fileInputStream3);
                    try {
                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                        try {
                            int i10 = this.f45956d;
                            if (i10 == 4) {
                                r0(bufferedInputStream, bufferedOutputStream);
                            } else if (i10 == 13) {
                                s0(bufferedInputStream, bufferedOutputStream);
                            } else if (i10 == 14) {
                                t0(bufferedInputStream, bufferedOutputStream);
                            }
                            androidx.exifinterface.media.c.c(bufferedInputStream);
                            androidx.exifinterface.media.c.c(bufferedOutputStream);
                            fileCreateTempFile.delete();
                            this.f45966n = null;
                        } catch (Exception e16) {
                            exc = e16;
                            inputStream = fileInputStream3;
                            fileInputStream2 = new FileInputStream(fileCreateTempFile);
                            if (this.f45953a != null) {
                            }
                            fileOutputStream2 = fileOutputStream3;
                            androidx.exifinterface.media.c.e(fileInputStream2, fileOutputStream2);
                            androidx.exifinterface.media.c.c(fileInputStream2);
                            androidx.exifinterface.media.c.c(fileOutputStream2);
                            throw new IOException("Failed to save new file", exc);
                        }
                    } catch (Exception e17) {
                        bufferedOutputStream = null;
                        inputStream = fileInputStream3;
                        exc = e17;
                    } catch (Throwable th9) {
                        th = th9;
                        bufferedOutputStream = null;
                        inputStream = bufferedInputStream;
                        androidx.exifinterface.media.c.c(inputStream);
                        androidx.exifinterface.media.c.c(bufferedOutputStream);
                        if (!z11) {
                        }
                        throw th;
                    }
                } catch (Exception e18) {
                    bufferedOutputStream = null;
                    inputStream = fileInputStream3;
                    exc = e18;
                    bufferedInputStream = null;
                }
            } catch (Exception e19) {
                e = e19;
                bufferedInputStream = null;
                bufferedOutputStream = null;
            }
        } catch (Exception e20) {
            e = e20;
            inputStream = fileInputStream;
            try {
                throw new IOException("Failed to copy original file to temp file", e);
            } catch (Throwable th10) {
                th = th10;
                androidx.exifinterface.media.c.c(inputStream);
                androidx.exifinterface.media.c.c(fileOutputStream);
                throw th;
            }
        } catch (Throwable th11) {
            th = th11;
            inputStream = fileInputStream;
            androidx.exifinterface.media.c.c(inputStream);
            androidx.exifinterface.media.c.c(fileOutputStream);
            throw th;
        }
    }

    @q0
    @SuppressLint({"AutoBoxing"})
    public Long r() {
        String strI = i("GPSDateStamp");
        String strI2 = i("GPSTimeStamp");
        if (strI == null || strI2 == null) {
            return null;
        }
        Pattern pattern = U7;
        if (!pattern.matcher(strI).matches() && !pattern.matcher(strI2).matches()) {
            return null;
        }
        String str = strI + StringUtil.SPACE + strI2;
        ParsePosition parsePosition = new ParsePosition(0);
        try {
            Date date = f45842m6.parse(str, parsePosition);
            if (date == null && (date = f45850n6.parse(str, parsePosition)) == null) {
                return null;
            }
            return Long.valueOf(date.getTime());
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Deprecated
    public boolean u(float[] fArr) {
        double[] dArrV = v();
        if (dArrV == null) {
            return false;
        }
        fArr[0] = (float) dArrV[0];
        fArr[1] = (float) dArrV[1];
        return true;
    }

    public void u0(double d10) {
        String str = d10 >= 0.0d ? "0" : "1";
        v0("GPSAltitude", new h(Math.abs(d10)).toString());
        v0("GPSAltitudeRef", str);
    }

    @q0
    public double[] v() {
        String strI = i("GPSLatitude");
        String strI2 = i("GPSLatitudeRef");
        String strI3 = i("GPSLongitude");
        String strI4 = i("GPSLongitudeRef");
        if (strI == null || strI2 == null || strI3 == null || strI4 == null) {
            return null;
        }
        try {
            return new double[]{c(strI, strI2), c(strI3, strI4)};
        } catch (IllegalArgumentException unused) {
            String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strI, strI2, strI3, strI4);
            return null;
        }
    }

    public void v0(@o0 String str, @q0 String str2) {
        f fVar;
        int i10;
        int i11;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = W7.matcher(strReplaceAll).find();
            boolean zFind2 = X7.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19) {
                return;
            }
            if (!zFind && !zFind2) {
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i12 = 2;
        int i13 = 1;
        if (strReplaceAll != null && f45803h7.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = V7.matcher(strReplaceAll);
                if (!matcher.find()) {
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = new h(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        }
        int i14 = 0;
        while (i14 < f45771d7.length) {
            if ((i14 != 4 || this.f45961i) && (fVar = f45795g7[i14].get(str3)) != null) {
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairJ = J(strReplaceAll);
                    if (fVar.f45992c == ((Integer) pairJ.first).intValue() || fVar.f45992c == ((Integer) pairJ.second).intValue()) {
                        i10 = fVar.f45992c;
                    } else {
                        int i15 = fVar.f45993d;
                        if (i15 == -1 || !(i15 == ((Integer) pairJ.first).intValue() || fVar.f45993d == ((Integer) pairJ.second).intValue())) {
                            int i16 = fVar.f45992c;
                            if (i16 == i13 || i16 == 7 || i16 == i12) {
                                i10 = i16;
                            } else if (f45917w) {
                                String[] strArr = G6;
                                String str4 = strArr[fVar.f45992c];
                                if (fVar.f45993d != -1) {
                                    new StringBuilder(", ").append(strArr[fVar.f45993d]);
                                }
                                String str5 = strArr[((Integer) pairJ.first).intValue()];
                                if (((Integer) pairJ.second).intValue() != -1) {
                                    new StringBuilder(", ").append(strArr[((Integer) pairJ.second).intValue()]);
                                }
                            }
                        } else {
                            i10 = fVar.f45993d;
                        }
                    }
                    switch (i10) {
                        case 1:
                            i11 = i13;
                            this.f45958f[i14].put(str3, d.a(strReplaceAll));
                            continue;
                        case 2:
                        case 7:
                            i11 = i13;
                            this.f45958f[i14].put(str3, d.h(strReplaceAll));
                            continue;
                        case 3:
                            i11 = i13;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                                iArr[i17] = Integer.parseInt(strArrSplit[i17]);
                            }
                            this.f45958f[i14].put(str3, d.n(iArr, this.f45960h));
                            continue;
                        case 4:
                            i11 = i13;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i18 = 0; i18 < strArrSplit2.length; i18++) {
                                jArr[i18] = Long.parseLong(strArrSplit2[i18]);
                            }
                            this.f45958f[i14].put(str3, d.j(jArr, this.f45960h));
                            continue;
                        case 5:
                            i11 = i13;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            h[] hVarArr = new h[strArrSplit3.length];
                            for (int i19 = 0; i19 < strArrSplit3.length; i19++) {
                                String[] strArrSplit4 = strArrSplit3[i19].split("/", -1);
                                hVarArr[i19] = new h((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[i11]));
                            }
                            this.f45958f[i14].put(str3, d.l(hVarArr, this.f45960h));
                            continue;
                        case 9:
                            i11 = i13;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i20 = 0; i20 < strArrSplit5.length; i20++) {
                                iArr2[i20] = Integer.parseInt(strArrSplit5[i20]);
                            }
                            this.f45958f[i14].put(str3, d.e(iArr2, this.f45960h));
                            continue;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            h[] hVarArr2 = new h[strArrSplit6.length];
                            int i21 = 0;
                            while (i21 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i21].split("/", -1);
                                hVarArr2[i21] = new h((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i13]));
                                i21++;
                                i13 = i13;
                            }
                            i11 = i13;
                            this.f45958f[i14].put(str3, d.g(hVarArr2, this.f45960h));
                            continue;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i22 = 0; i22 < strArrSplit8.length; i22++) {
                                dArr[i22] = Double.parseDouble(strArrSplit8[i22]);
                            }
                            this.f45958f[i14].put(str3, d.c(dArr, this.f45960h));
                            break;
                    }
                } else {
                    this.f45958f[i14].remove(str3);
                }
                i11 = i13;
            } else {
                i11 = i13;
            }
            i14++;
            i13 = i11;
            i12 = 2;
        }
    }

    @c1({c1.a.LIBRARY})
    public void w0(@o0 Long l10) {
        if (l10 == null) {
            throw new NullPointerException("Timestamp should not be null.");
        }
        if (l10.longValue() < 0) {
            throw new IllegalArgumentException("Timestamp should a positive value.");
        }
        String string = Long.toString(l10.longValue() % 1000);
        for (int length = string.length(); length < 3; length++) {
            string = q2.a("0", string);
        }
        v0("DateTime", f45842m6.format(new Date(l10.longValue())));
        v0("SubSecTime", string);
    }

    public void x0(Location location) {
        if (location == null) {
            return;
        }
        v0("GPSProcessingMethod", location.getProvider());
        y0(location.getLatitude(), location.getLongitude());
        u0(location.getAltitude());
        v0("GPSSpeedRef", "K");
        v0("GPSSpeed", new h((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = f45842m6.format(new Date(location.getTime())).split("\\s+", -1);
        v0("GPSDateStamp", strArrSplit[0]);
        v0("GPSTimeStamp", strArrSplit[1]);
    }

    public void y0(double d10, double d11) {
        if (d10 < -90.0d || d10 > 90.0d || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Latitude value " + d10 + " is not valid.");
        }
        if (d11 < -180.0d || d11 > 180.0d || Double.isNaN(d11)) {
            throw new IllegalArgumentException("Longitude value " + d11 + " is not valid.");
        }
        v0("GPSLatitudeRef", d10 >= 0.0d ? "N" : "S");
        v0("GPSLatitude", b(Math.abs(d10)));
        v0("GPSLongitudeRef", d11 >= 0.0d ? "E" : "W");
        v0("GPSLongitude", b(Math.abs(d11)));
    }

    /* JADX INFO: renamed from: androidx.exifinterface.media.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExifInterface.java */
    private static class C0399b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f45977f = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final DataInputStream f45978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f45979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ByteOrder f45980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f45981d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45982e;

        C0399b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f45982e = bArr.length;
        }

        public int a() {
            return this.f45982e;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f45978a.available();
        }

        public int b() {
            return this.f45979b;
        }

        public long c() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        public void d(ByteOrder byteOrder) {
            this.f45980c = byteOrder;
        }

        public void e(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int iSkip = (int) this.f45978a.skip(i12);
                if (iSkip <= 0) {
                    if (this.f45981d == null) {
                        this.f45981d = new byte[8192];
                    }
                    iSkip = this.f45978a.read(this.f45981d, 0, Math.min(8192, i12));
                    if (iSkip == -1) {
                        throw new EOFException(y4.a("Reached EOF while skipping ", i10, " bytes."));
                    }
                }
                i11 += iSkip;
            }
            this.f45979b += i11;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f45979b++;
            return this.f45978a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f45979b++;
            return this.f45978a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f45979b++;
            int i10 = this.f45978a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f45979b += 2;
            return this.f45978a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f45979b += i11;
            this.f45978a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f45979b += 4;
            int i10 = this.f45978a.read();
            int i11 = this.f45978a.read();
            int i12 = this.f45978a.read();
            int i13 = this.f45978a.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f45980c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f45980c);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f45979b += 8;
            int i10 = this.f45978a.read();
            int i11 = this.f45978a.read();
            int i12 = this.f45978a.read();
            int i13 = this.f45978a.read();
            int i14 = this.f45978a.read();
            int i15 = this.f45978a.read();
            int i16 = this.f45978a.read();
            int i17 = this.f45978a.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f45980c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f45980c);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f45979b += 2;
            int i10 = this.f45978a.read();
            int i11 = this.f45978a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f45980c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i10 << 8) + i11);
            }
            throw new IOException("Invalid byte order: " + this.f45980c);
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f45979b += 2;
            return this.f45978a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f45979b++;
            return this.f45978a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f45979b += 2;
            int i10 = this.f45978a.read();
            int i11 = this.f45978a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f45980c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f45980c);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        C0399b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f45978a.read(bArr, i10, i11);
            this.f45979b += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f45979b += bArr.length;
            this.f45978a.readFully(bArr);
        }

        C0399b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f45978a = dataInputStream;
            dataInputStream.mark(0);
            this.f45979b = 0;
            this.f45980c = byteOrder;
            this.f45982e = inputStream instanceof C0399b ? ((C0399b) inputStream).a() : -1;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class i extends C0399b {
        i(byte[] bArr) throws IOException {
            super(bArr);
            this.f45978a.mark(Integer.MAX_VALUE);
        }

        public void f(long j10) throws IOException {
            int i10 = this.f45979b;
            if (i10 > j10) {
                this.f45979b = 0;
                this.f45978a.reset();
            } else {
                j10 -= (long) i10;
            }
            e((int) j10);
        }

        i(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f45978a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f45990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f45991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f45992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f45993d;

        f(String str, int i10, int i11) {
            this.f45991b = str;
            this.f45990a = i10;
            this.f45992c = i11;
            this.f45993d = -1;
        }

        boolean a(int i10) {
            int i11;
            int i12 = this.f45992c;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f45993d) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        f(String str, int i10, int i11, int i12) {
            this.f45991b = str;
            this.f45990a = i10;
            this.f45992c = i11;
            this.f45993d = i12;
        }
    }

    public b(@o0 String str) throws Throwable {
        f[][] fVarArr = f45771d7;
        this.f45958f = new HashMap[fVarArr.length];
        this.f45959g = new HashSet(fVarArr.length);
        this.f45960h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            O(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public b(@o0 FileDescriptor fileDescriptor) throws Throwable {
        boolean z10;
        FileInputStream fileInputStream;
        Throwable th;
        f[][] fVarArr = f45771d7;
        this.f45958f = new HashMap[fVarArr.length];
        this.f45959g = new HashSet(fVarArr.length);
        this.f45960h = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            this.f45955c = null;
            this.f45953a = null;
            if (X(fileDescriptor)) {
                this.f45954b = fileDescriptor;
                try {
                    fileDescriptor = c.a.b(fileDescriptor);
                    z10 = true;
                } catch (Exception e10) {
                    throw new IOException("Failed to duplicate file descriptor", e10);
                }
            } else {
                this.f45954b = null;
                z10 = false;
            }
            try {
                fileInputStream = new FileInputStream(fileDescriptor);
                try {
                    e0(fileInputStream);
                    androidx.exifinterface.media.c.c(fileInputStream);
                    if (z10) {
                        androidx.exifinterface.media.c.b(fileDescriptor);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    androidx.exifinterface.media.c.c(fileInputStream);
                    if (z10) {
                        androidx.exifinterface.media.c.b(fileDescriptor);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                fileInputStream = null;
                th = th3;
            }
        } else {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
    }

    public b(@o0 InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(@o0 InputStream inputStream, int i10) throws Throwable {
        f[][] fVarArr = f45771d7;
        this.f45958f = new HashMap[fVarArr.length];
        this.f45959g = new HashSet(fVarArr.length);
        this.f45960h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f45953a = null;
            if (i10 == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, f45827k7.length);
                if (!P(bufferedInputStream)) {
                    return;
                }
                this.f45957e = true;
                this.f45955c = null;
                this.f45954b = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f45955c = (AssetManager.AssetInputStream) inputStream;
                this.f45954b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (X(fileInputStream.getFD())) {
                    this.f45955c = null;
                    this.f45954b = fileInputStream.getFD();
                } else {
                    this.f45955c = null;
                    this.f45954b = null;
                }
            }
            e0(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}