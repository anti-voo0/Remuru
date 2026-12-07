package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.appcompat.widget.o1;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.k;
import java.util.List;

/* JADX INFO: compiled from: ResourceDrawableDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements k<Uri, Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f75801b = "android";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f75802c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f75803d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f75804e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f75805f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f75806g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f75807h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f75808a;

    public e(Context context) {
        this.f75808a = context.getApplicationContext();
    }

    @o0
    private Context d(Uri uri, String str) {
        if (str.equals(this.f75808a.getPackageName())) {
            return this.f75808a;
        }
        try {
            return this.f75808a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            if (str.contains(this.f75808a.getPackageName())) {
                return this.f75808a;
            }
            throw new IllegalArgumentException(o1.a("Failed to obtain context or unrecognized Uri format for: ", uri), e10);
        }
    }

    @v
    private int e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException(o1.a("Unrecognized Uri format: ", uri), e10);
        }
    }

    @v
    private int f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException(o1.a("Failed to find resource id for: ", uri));
    }

    @v
    private int g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return e(uri);
        }
        throw new IllegalArgumentException(o1.a("Unrecognized Uri format: ", uri));
    }

    @Override // com.bumptech.glide.load.k
    @q0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public u<Drawable> b(@o0 Uri uri, int i10, int i11, @o0 i iVar) {
        Context contextD = d(uri, uri.getAuthority());
        return d.e(a.b(this.f75808a, contextD, g(contextD, uri)));
    }

    @Override // com.bumptech.glide.load.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean a(@o0 Uri uri, @o0 i iVar) {
        return uri.getScheme().equals("android.resource");
    }
}