package androidx.print;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.print.pdf.PrintedPdfDocument;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.compose.material3.bb;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: PrintHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f60926h = 3500;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f60929k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f60930l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SuppressLint({"InlinedApi"})
    public static final int f60931m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SuppressLint({"InlinedApi"})
    public static final int f60932n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f60933o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f60934p = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f60935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    BitmapFactory.Options f60936b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Object f60937c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f60938d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f60939e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f60940f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f60925g = "PrintHelper";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final boolean f60927i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final boolean f60928j = true;

    /* JADX INFO: renamed from: androidx.print.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PrintHelper.java */
    class AsyncTaskC0544a extends AsyncTask<Void, Void, Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CancellationSignal f60941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PrintAttributes f60942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Bitmap f60943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ PrintAttributes f60944d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f60945e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptor f60946f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ PrintDocumentAdapter.WriteResultCallback f60947g;

        AsyncTaskC0544a(CancellationSignal cancellationSignal, PrintAttributes printAttributes, Bitmap bitmap, PrintAttributes printAttributes2, int i10, ParcelFileDescriptor parcelFileDescriptor, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            this.f60941a = cancellationSignal;
            this.f60942b = printAttributes;
            this.f60943c = bitmap;
            this.f60944d = printAttributes2;
            this.f60945e = i10;
            this.f60946f = parcelFileDescriptor;
            this.f60947g = writeResultCallback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Throwable doInBackground(Void... voidArr) {
            RectF rectF;
            try {
                if (this.f60941a.isCanceled()) {
                    return null;
                }
                PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(a.this.f60935a, this.f60942b);
                Bitmap bitmapA = a.a(this.f60943c, this.f60942b.getColorMode());
                if (this.f60941a.isCanceled()) {
                    return null;
                }
                try {
                    PdfDocument.Page pageStartPage = printedPdfDocument.startPage(1);
                    boolean z10 = a.f60928j;
                    if (z10) {
                        rectF = new RectF(pageStartPage.getInfo().getContentRect());
                    } else {
                        PrintedPdfDocument printedPdfDocument2 = new PrintedPdfDocument(a.this.f60935a, this.f60944d);
                        PdfDocument.Page pageStartPage2 = printedPdfDocument2.startPage(1);
                        RectF rectF2 = new RectF(pageStartPage2.getInfo().getContentRect());
                        printedPdfDocument2.finishPage(pageStartPage2);
                        printedPdfDocument2.close();
                        rectF = rectF2;
                    }
                    Matrix matrixD = a.d(bitmapA.getWidth(), bitmapA.getHeight(), rectF, this.f60945e);
                    if (!z10) {
                        matrixD.postTranslate(rectF.left, rectF.top);
                        pageStartPage.getCanvas().clipRect(rectF);
                    }
                    pageStartPage.getCanvas().drawBitmap(bitmapA, matrixD, null);
                    printedPdfDocument.finishPage(pageStartPage);
                    if (this.f60941a.isCanceled()) {
                        printedPdfDocument.close();
                        ParcelFileDescriptor parcelFileDescriptor = this.f60946f;
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (bitmapA != this.f60943c) {
                            bitmapA.recycle();
                        }
                        return null;
                    }
                    printedPdfDocument.writeTo(new FileOutputStream(this.f60946f.getFileDescriptor()));
                    printedPdfDocument.close();
                    ParcelFileDescriptor parcelFileDescriptor2 = this.f60946f;
                    if (parcelFileDescriptor2 != null) {
                        try {
                            parcelFileDescriptor2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (bitmapA != this.f60943c) {
                        bitmapA.recycle();
                    }
                    return null;
                } finally {
                }
            } catch (Throwable th) {
                return th;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Throwable th) {
            if (this.f60941a.isCanceled()) {
                this.f60947g.onWriteCancelled();
            } else if (th == null) {
                this.f60947g.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
            } else {
                this.f60947g.onWriteFailed(null);
            }
        }
    }

    /* JADX INFO: compiled from: PrintHelper.java */
    public interface b {
        void onFinish();
    }

    /* JADX INFO: compiled from: PrintHelper.java */
    @x0(19)
    private class c extends PrintDocumentAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f60950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Bitmap f60951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f60952d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private PrintAttributes f60953e;

        c(String str, int i10, Bitmap bitmap, b bVar) {
            this.f60949a = str;
            this.f60950b = i10;
            this.f60951c = bitmap;
            this.f60952d = bVar;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            b bVar = this.f60952d;
            if (bVar != null) {
                bVar.onFinish();
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.f60953e = printAttributes2;
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f60949a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            a.this.r(this.f60953e, this.f60950b, this.f60951c, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    /* JADX INFO: compiled from: PrintHelper.java */
    @x0(19)
    private class d extends PrintDocumentAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f60955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Uri f60956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final b f60957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f60958d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        PrintAttributes f60959e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        AsyncTask<Uri, Boolean, Bitmap> f60960f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Bitmap f60961g = null;

        /* JADX INFO: renamed from: androidx.print.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrintHelper.java */
        class AsyncTaskC0545a extends AsyncTask<Uri, Boolean, Bitmap> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CancellationSignal f60963a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ PrintAttributes f60964b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ PrintAttributes f60965c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ PrintDocumentAdapter.LayoutResultCallback f60966d;

            /* JADX INFO: renamed from: androidx.print.a$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PrintHelper.java */
            class C0546a implements CancellationSignal.OnCancelListener {
                C0546a() {
                }

                @Override // android.os.CancellationSignal.OnCancelListener
                public void onCancel() {
                    d.this.a();
                    AsyncTaskC0545a.this.cancel(false);
                }
            }

            AsyncTaskC0545a(CancellationSignal cancellationSignal, PrintAttributes printAttributes, PrintAttributes printAttributes2, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback) {
                this.f60963a = cancellationSignal;
                this.f60964b = printAttributes;
                this.f60965c = printAttributes2;
                this.f60966d = layoutResultCallback;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Bitmap doInBackground(Uri... uriArr) {
                try {
                    d dVar = d.this;
                    return a.this.i(dVar.f60956b);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onCancelled(Bitmap bitmap) {
                this.f60966d.onLayoutCancelled();
                d.this.f60960f = null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onPostExecute(Bitmap bitmap) {
                Bitmap bitmapCreateBitmap;
                PrintAttributes.MediaSize mediaSize;
                super.onPostExecute(bitmap);
                if (bitmap == null || (a.f60927i && a.this.f60940f != 0)) {
                    bitmapCreateBitmap = bitmap;
                } else {
                    synchronized (this) {
                        mediaSize = d.this.f60959e.getMediaSize();
                    }
                    if (mediaSize != null && mediaSize.isPortrait() != a.g(bitmap)) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(90.0f);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    }
                }
                d.this.f60961g = bitmapCreateBitmap;
                if (bitmapCreateBitmap != null) {
                    this.f60966d.onLayoutFinished(new PrintDocumentInfo.Builder(d.this.f60955a).setContentType(1).setPageCount(1).build(), true ^ this.f60964b.equals(this.f60965c));
                } else {
                    this.f60966d.onLayoutFailed(null);
                }
                d.this.f60960f = null;
            }

            @Override // android.os.AsyncTask
            protected void onPreExecute() {
                this.f60963a.setOnCancelListener(new C0546a());
            }
        }

        d(String str, Uri uri, b bVar, int i10) {
            this.f60955a = str;
            this.f60956b = uri;
            this.f60957c = bVar;
            this.f60958d = i10;
        }

        void a() {
            synchronized (a.this.f60937c) {
                try {
                    a aVar = a.this;
                    if (aVar.f60936b != null) {
                        aVar.f60936b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            a();
            AsyncTask<Uri, Boolean, Bitmap> asyncTask = this.f60960f;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            b bVar = this.f60957c;
            if (bVar != null) {
                bVar.onFinish();
            }
            Bitmap bitmap = this.f60961g;
            if (bitmap != null) {
                bitmap.recycle();
                this.f60961g = null;
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) throws Throwable {
            synchronized (this) {
                try {
                    this.f60959e = printAttributes2;
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            }
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.f60961g != null) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f60955a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
            } else {
                this.f60960f = new AsyncTaskC0545a(cancellationSignal, printAttributes2, printAttributes, layoutResultCallback).execute(new Uri[0]);
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            a.this.r(this.f60959e, this.f60958d, this.f60961g, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    public a(@o0 Context context) {
        this.f60935a = context;
    }

    static Bitmap a(Bitmap bitmap, int i10) {
        if (i10 != 1) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    @x0(19)
    private static PrintAttributes.Builder b(PrintAttributes printAttributes) {
        PrintAttributes.Builder minMargins = new PrintAttributes.Builder().setMediaSize(printAttributes.getMediaSize()).setResolution(printAttributes.getResolution()).setMinMargins(printAttributes.getMinMargins());
        if (printAttributes.getColorMode() != 0) {
            minMargins.setColorMode(printAttributes.getColorMode());
        }
        if (printAttributes.getDuplexMode() != 0) {
            minMargins.setDuplexMode(printAttributes.getDuplexMode());
        }
        return minMargins;
    }

    static Matrix d(int i10, int i11, RectF rectF, int i12) {
        Matrix matrix = new Matrix();
        float f10 = i10;
        float fWidth = rectF.width() / f10;
        float fMax = i12 == 2 ? Math.max(fWidth, rectF.height() / i11) : Math.min(fWidth, rectF.height() / i11);
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(bb.a(f10, fMax, rectF.width(), 2.0f), bb.a(i11, fMax, rectF.height(), 2.0f));
        return matrix;
    }

    static boolean g(Bitmap bitmap) {
        return bitmap.getWidth() <= bitmap.getHeight();
    }

    private Bitmap h(Uri uri, BitmapFactory.Options options) throws Throwable {
        Context context;
        if (uri == null || (context = this.f60935a) == null) {
            throw new IllegalArgumentException("bad argument to loadBitmap");
        }
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return bitmapDecodeStream;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean q() {
        return true;
    }

    public int c() {
        return this.f60939e;
    }

    public int e() {
        int i10 = this.f60940f;
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public int f() {
        return this.f60938d;
    }

    Bitmap i(Uri uri) throws Throwable {
        BitmapFactory.Options options;
        if (uri == null || this.f60935a == null) {
            throw new IllegalArgumentException("bad argument to getScaledBitmap");
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        h(uri, options2);
        int i10 = options2.outWidth;
        int i11 = options2.outHeight;
        if (i10 > 0 && i11 > 0) {
            int iMax = Math.max(i10, i11);
            int i12 = 1;
            while (iMax > f60926h) {
                iMax >>>= 1;
                i12 <<= 1;
            }
            if (i12 > 0 && Math.min(i10, i11) / i12 > 0) {
                synchronized (this.f60937c) {
                    options = new BitmapFactory.Options();
                    this.f60936b = options;
                    options.inMutable = true;
                    options.inSampleSize = i12;
                }
                try {
                    Bitmap bitmapH = h(uri, options);
                    synchronized (this.f60937c) {
                        this.f60936b = null;
                    }
                    return bitmapH;
                } catch (Throwable th) {
                    synchronized (this.f60937c) {
                        this.f60936b = null;
                        throw th;
                    }
                }
            }
        }
        return null;
    }

    public void j(@o0 String str, @o0 Bitmap bitmap) {
        k(str, bitmap, null);
    }

    public void k(@o0 String str, @o0 Bitmap bitmap, @q0 b bVar) {
        if (bitmap == null) {
            return;
        }
        ((PrintManager) this.f60935a.getSystemService("print")).print(str, new c(str, this.f60938d, bitmap, bVar), new PrintAttributes.Builder().setMediaSize(g(bitmap) ? PrintAttributes.MediaSize.UNKNOWN_PORTRAIT : PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE).setColorMode(this.f60939e).build());
    }

    public void l(@o0 String str, @o0 Uri uri) throws FileNotFoundException {
        m(str, uri, null);
    }

    public void m(@o0 String str, @o0 Uri uri, @q0 b bVar) throws FileNotFoundException {
        d dVar = new d(str, uri, bVar, this.f60938d);
        PrintManager printManager = (PrintManager) this.f60935a.getSystemService("print");
        PrintAttributes.Builder builder = new PrintAttributes.Builder();
        builder.setColorMode(this.f60939e);
        int i10 = this.f60940f;
        if (i10 == 1 || i10 == 0) {
            builder.setMediaSize(PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE);
        } else if (i10 == 2) {
            builder.setMediaSize(PrintAttributes.MediaSize.UNKNOWN_PORTRAIT);
        }
        printManager.print(str, dVar, builder.build());
    }

    public void n(int i10) {
        this.f60939e = i10;
    }

    public void o(int i10) {
        this.f60940f = i10;
    }

    public void p(int i10) {
        this.f60938d = i10;
    }

    @x0(19)
    void r(PrintAttributes printAttributes, int i10, Bitmap bitmap, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        new AsyncTaskC0544a(cancellationSignal, f60928j ? printAttributes : b(printAttributes).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build(), bitmap, printAttributes, i10, parcelFileDescriptor, writeResultCallback).execute(new Void[0]);
    }
}