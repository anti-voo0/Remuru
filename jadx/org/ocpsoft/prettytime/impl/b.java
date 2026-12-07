package org.ocpsoft.prettytime.impl;

import java.util.Locale;
import java.util.ResourceBundle;
import org.ocpsoft.prettytime.Duration;
import org.ocpsoft.prettytime.LocaleAware;
import org.ocpsoft.prettytime.TimeFormat;

/* JADX INFO: compiled from: ResourcesTimeFormat.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends org.ocpsoft.prettytime.format.a implements TimeFormat, LocaleAware<b> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ResourcesTimeUnit f117939r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TimeFormat f117940s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f117941t;

    public b(ResourcesTimeUnit resourcesTimeUnit) {
        this.f117939r = resourcesTimeUnit;
    }

    @Override // org.ocpsoft.prettytime.format.a, org.ocpsoft.prettytime.TimeFormat
    public String a(Duration duration, String str) {
        TimeFormat timeFormat = this.f117940s;
        return timeFormat == null ? super.a(duration, str) : timeFormat.a(duration, str);
    }

    @Override // org.ocpsoft.prettytime.format.a, org.ocpsoft.prettytime.TimeFormat
    public String b(Duration duration) {
        TimeFormat timeFormat = this.f117940s;
        return timeFormat == null ? super.b(duration) : timeFormat.b(duration);
    }

    @Override // org.ocpsoft.prettytime.format.a, org.ocpsoft.prettytime.TimeFormat
    public String c(Duration duration, String str) {
        TimeFormat timeFormat = this.f117940s;
        return timeFormat == null ? a(duration, str) : timeFormat.c(duration, str);
    }

    @Override // org.ocpsoft.prettytime.format.a, org.ocpsoft.prettytime.TimeFormat
    public String d(Duration duration) {
        TimeFormat timeFormat = this.f117940s;
        return timeFormat == null ? super.d(duration) : timeFormat.d(duration);
    }

    @Override // org.ocpsoft.prettytime.LocaleAware
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public b setLocale(Locale locale) {
        ResourceBundle bundle;
        String str = this.f117941t;
        if (str != null) {
            try {
                bundle = ResourceBundle.getBundle(str, locale);
            } catch (Exception unused) {
                bundle = null;
            }
        } else {
            bundle = null;
        }
        if (bundle == null) {
            this.f117939r.getClass();
            bundle = ResourceBundle.getBundle("org.ocpsoft.prettytime.i18n.Resources", locale);
        }
        if (bundle instanceof c) {
            TimeFormat timeFormatA = ((c) bundle).a(this.f117939r);
            if (timeFormatA != null) {
                this.f117940s = timeFormatA;
            }
        } else {
            this.f117940s = null;
        }
        if (this.f117940s == null) {
            v(bundle.getString(this.f117939r.e().concat("Pattern")));
            o(bundle.getString(this.f117939r.e().concat("FuturePrefix")));
            q(bundle.getString(this.f117939r.e().concat("FutureSuffix")));
            s(bundle.getString(this.f117939r.e().concat("PastPrefix")));
            u(bundle.getString(this.f117939r.e().concat("PastSuffix")));
            y(bundle.getString(this.f117939r.e().concat("SingularName")));
            w(bundle.getString(this.f117939r.e().concat("PluralName")));
            try {
                n(bundle.getString(this.f117939r.e().concat("FuturePluralName")));
            } catch (Exception unused2) {
            }
            try {
                p(bundle.getString(this.f117939r.e().concat("FutureSingularName")));
            } catch (Exception unused3) {
            }
            try {
                r(bundle.getString(this.f117939r.e().concat("PastPluralName")));
            } catch (Exception unused4) {
            }
            try {
                t(bundle.getString(this.f117939r.e().concat("PastSingularName")));
            } catch (Exception unused5) {
            }
        }
        return this;
    }

    public b(ResourcesTimeUnit resourcesTimeUnit, String str) {
        this.f117939r = resourcesTimeUnit;
        this.f117941t = str;
    }
}