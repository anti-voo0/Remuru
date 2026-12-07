package androidx.core.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.x0;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: DocumentsContractCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43284a = "tree";

    /* JADX INFO: compiled from: DocumentsContractCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f43285a = 512;

        private a() {
        }
    }

    /* JADX INFO: compiled from: DocumentsContractCompat.java */
    @x0(21)
    private static class b {
        private b() {
        }

        static Uri a(String str, String str2) {
            return DocumentsContract.buildChildDocumentsUri(str, str2);
        }

        static Uri b(Uri uri, String str) {
            return DocumentsContract.buildChildDocumentsUriUsingTree(uri, str);
        }

        static Uri c(Uri uri, String str) {
            return DocumentsContract.buildDocumentUriUsingTree(uri, str);
        }

        public static Uri d(String str, String str2) {
            return DocumentsContract.buildTreeDocumentUri(str, str2);
        }

        static Uri e(ContentResolver contentResolver, Uri uri, String str, String str2) throws FileNotFoundException {
            return DocumentsContract.createDocument(contentResolver, uri, str, str2);
        }

        static String f(Uri uri) {
            return DocumentsContract.getTreeDocumentId(uri);
        }

        static Uri g(ContentResolver contentResolver, Uri uri, String str) throws FileNotFoundException {
            return DocumentsContract.renameDocument(contentResolver, uri, str);
        }
    }

    /* JADX INFO: renamed from: androidx.core.provider.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DocumentsContractCompat.java */
    @x0(24)
    private static class C0351c {
        private C0351c() {
        }

        static boolean a(Uri uri) {
            return DocumentsContract.isTreeUri(uri);
        }

        static boolean b(ContentResolver contentResolver, Uri uri, Uri uri2) throws FileNotFoundException {
            return DocumentsContract.removeDocument(contentResolver, uri, uri2);
        }
    }

    private c() {
    }

    public static Uri a(String str, String str2) {
        return DocumentsContract.buildChildDocumentsUri(str, str2);
    }

    public static Uri b(Uri uri, String str) {
        return DocumentsContract.buildChildDocumentsUriUsingTree(uri, str);
    }

    public static Uri c(String str, String str2) {
        return DocumentsContract.buildDocumentUri(str, str2);
    }

    public static Uri d(Uri uri, String str) {
        return DocumentsContract.buildDocumentUriUsingTree(uri, str);
    }

    public static Uri e(String str, String str2) {
        return DocumentsContract.buildTreeDocumentUri(str, str2);
    }

    public static Uri f(ContentResolver contentResolver, Uri uri, String str, String str2) throws FileNotFoundException {
        return DocumentsContract.createDocument(contentResolver, uri, str, str2);
    }

    public static String g(Uri uri) {
        return DocumentsContract.getDocumentId(uri);
    }

    public static String h(Uri uri) {
        return DocumentsContract.getTreeDocumentId(uri);
    }

    public static boolean i(Context context, Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }

    public static boolean j(Uri uri) {
        return DocumentsContract.isTreeUri(uri);
    }

    public static boolean k(ContentResolver contentResolver, Uri uri, Uri uri2) throws FileNotFoundException {
        return DocumentsContract.removeDocument(contentResolver, uri, uri2);
    }

    public static Uri l(ContentResolver contentResolver, Uri uri, String str) throws FileNotFoundException {
        return DocumentsContract.renameDocument(contentResolver, uri, str);
    }
}