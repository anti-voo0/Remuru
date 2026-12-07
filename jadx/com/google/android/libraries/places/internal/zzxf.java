package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.base.j0;
import com.google.common.collect.y6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okio.h1;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.c
public final class zzxf {
    private static final y6 zza = y6.U("applet", "base", "embed", "math", "meta", "object", "svg", "template");
    private static final y6 zzb = y6.M("script");
    private static final y6 zzc = y6.M("style");
    private static final y6 zzd = y6.U("area", "br", "col", "hr", "img", "input", "link", "param", "source", "track", "wbr");
    private static final y6 zzh;
    private static final y6 zzi;
    private final String zze;
    private final Map zzf = new LinkedHashMap();
    private final List zzg = new ArrayList();

    static {
        y6.M("input");
        y6.M("form");
        y6.M("script");
        y6.O("button", "input");
        y6.O("button", "input");
        zzh = y6.O("a", "area");
        zzi = y6.U("alternate", "author", "bookmark", "canonical", "cite", "help", "icon", "license", "next", "prefetch", "dns-prefetch", "prerender", "preconnect", "preload", "prev", "search", "subresource");
        y6.M("form");
        y6.M("input");
        y6.O("input", "textarea");
        y6.T("audio", "img", "input", "source", "video");
        y6.M("iframe");
    }

    public zzxf(String str) {
        if (!"a".matches("[a-z0-9-]+")) {
            throw new IllegalArgumentException("Invalid element name \"a\". Only lowercase letters, numbers and '-' allowed.");
        }
        if (zza.contains("a")) {
            throw new IllegalArgumentException("Element \"a\" is not supported.");
        }
        this.zze = "a";
    }

    public final zzxf zza(zzxh zzxhVar) {
        String str;
        y6 y6Var = zzh;
        String str2 = this.zze;
        if (!y6Var.contains(str2) && !str2.equals("link")) {
            throw new IllegalArgumentException("Attribute \"href\" with a SafeUrl value can only be used by one of the following elements: ".concat(String.valueOf(y6Var)));
        }
        if (str2.equals("link") && (str = (String) this.zzf.get("rel")) != null && !zzi.contains(str.toLowerCase(Locale.ENGLISH))) {
            throw new IllegalArgumentException(v0.a(new StringBuilder(str.length() + w.Z1), "SafeUrl values for the href attribute are not allowed on <link rel=", str, ">. Did you intend to use a TrustedResourceUrl?"));
        }
        String strZza = zzxhVar.zza();
        Map map = this.zzf;
        int i10 = zzxc.zza;
        map.put("href", zzatx.zzb(strZza, h1.f115766c));
        return this;
    }

    public final zzxf zzb(String str) {
        Iterator it = Arrays.asList(zzxg.zza(str)).iterator();
        y6 y6Var = zzd;
        String str2 = this.zze;
        j0.x0(!y6Var.contains(str2), "Element \"%s\" is a void element and so cannot have content.", str2);
        j0.x0(!zzb.contains(str2), "Element \"%s\" requires SafeScript contents, not SafeHTML or text.", str2);
        j0.x0(!zzc.contains(str2), "Element \"%s\" requires SafeStyleSheet contents, not SafeHTML or text.", str2);
        while (it.hasNext()) {
            this.zzg.add(((zzxe) it.next()).zza());
        }
        return this;
    }

    public final zzxe zzc() {
        StringBuilder sb2 = new StringBuilder("<");
        String str = this.zze;
        sb2.append(str);
        for (Map.Entry entry : this.zzf.entrySet()) {
            sb2.append(" ");
            sb2.append((String) entry.getKey());
            sb2.append("=\"");
            sb2.append(zzxc.zza((String) entry.getValue()));
            sb2.append("\"");
        }
        boolean zContains = zzd.contains(str);
        sb2.append(">");
        if (!zContains) {
            Iterator it = this.zzg.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
            }
            androidx.concurrent.futures.a.a(sb2, "</", str, ">");
        }
        return new zzxe(sb2.toString());
    }
}