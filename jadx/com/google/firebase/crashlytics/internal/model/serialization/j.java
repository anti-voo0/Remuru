package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.Base64;
import android.util.JsonReader;
import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.encoders.a f89134a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
    interface a<T> {
        T a(@o0 JsonReader jsonReader) throws IOException;
    }

    static {
        com.google.firebase.encoders.json.e eVar = new com.google.firebase.encoders.json.e();
        com.google.firebase.crashlytics.internal.model.a.f88754b.a(eVar);
        eVar.l(true);
        f89134a = eVar.j();
    }

    @o0
    private static g0.f.d.AbstractC0954d A(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.AbstractC0954d.a aVarA = g0.f.d.AbstractC0954d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("content")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g0.f.d.e B(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.e.a aVarA = g0.f.d.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parameterKey":
                    aVarA.b(jsonReader.nextString());
                    break;
                case "templateVersion":
                    aVarA.e(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    aVarA.d(K(jsonReader));
                    break;
                case "parameterValue":
                    aVarA.c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @o0
    private static g0.f.d.AbstractC0955f C(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.AbstractC0955f.a aVarA = g0.f.d.AbstractC0955f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("assignments")) {
                aVarA.b(p(jsonReader, new i()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @o0
    private static g0.f.d.a.b.AbstractC0948d D(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.a.b.AbstractC0948d.AbstractC0949a abstractC0949aA = g0.f.d.a.b.AbstractC0948d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC0949aA.b(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0949aA.c(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0949aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0949aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g0.f.d.a.b.e E(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.a.b.e.AbstractC0950a abstractC0950aA = g0.f.d.a.b.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0950aA.b(p(jsonReader, new com.google.firebase.crashlytics.internal.model.serialization.a()));
                    break;
                case "name":
                    abstractC0950aA.d(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0950aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0950aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g0.e.b F(@o0 JsonReader jsonReader) throws IOException {
        g0.e.b.a aVarA = g0.e.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                aVarA.c(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                aVarA.b(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @o0
    private static g0.e G(@o0 JsonReader jsonReader) throws IOException {
        g0.e.a aVarA = g0.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("files")) {
                aVarA.b(p(jsonReader, new h()));
            } else if (strNextName.equals("orgId")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @o0
    private static g0.f.e H(@o0 JsonReader jsonReader) throws IOException {
        g0.f.e.a aVarA = g0.f.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildVersion":
                    aVarA.b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarA.c(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "platform":
                    aVarA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g0.f.d.a.c I(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.a.c.AbstractC0953a abstractC0953aA = g0.f.d.a.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    abstractC0953aA.d(jsonReader.nextInt());
                    break;
                case "processName":
                    abstractC0953aA.e(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    abstractC0953aA.b(jsonReader.nextBoolean());
                    break;
                case "importance":
                    abstractC0953aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0953aA.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @o0
    private static g0 J(@o0 JsonReader jsonReader) throws IOException {
        g0.c cVarB = g0.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            byte b10 = -1;
            switch (strNextName.hashCode()) {
                case -2118372775:
                    if (strNextName.equals("ndkPayload")) {
                        b10 = 0;
                    }
                    break;
                case -1962630338:
                    if (strNextName.equals("sdkVersion")) {
                        b10 = 1;
                    }
                    break;
                case -1907185581:
                    if (strNextName.equals("appQualitySessionId")) {
                        b10 = 2;
                    }
                    break;
                case -1375141843:
                    if (strNextName.equals("appExitInfo")) {
                        b10 = 3;
                    }
                    break;
                case -911706486:
                    if (strNextName.equals("buildVersion")) {
                        b10 = 4;
                    }
                    break;
                case -401988390:
                    if (strNextName.equals("firebaseAuthenticationToken")) {
                        b10 = 5;
                    }
                    break;
                case 344431858:
                    if (strNextName.equals("gmpAppId")) {
                        b10 = 6;
                    }
                    break;
                case 719853845:
                    if (strNextName.equals("installationUuid")) {
                        b10 = 7;
                    }
                    break;
                case 1047652060:
                    if (strNextName.equals("firebaseInstallationId")) {
                        b10 = 8;
                    }
                    break;
                case 1874684019:
                    if (strNextName.equals("platform")) {
                        b10 = 9;
                    }
                    break;
                case 1975623094:
                    if (strNextName.equals("displayVersion")) {
                        b10 = 10;
                    }
                    break;
                case 1984987798:
                    if (strNextName.equals("session")) {
                        b10 = com.google.common.base.c.f81822m;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    cVarB.j(G(jsonReader));
                    break;
                case 1:
                    cVarB.l(jsonReader.nextString());
                    break;
                case 2:
                    cVarB.c(jsonReader.nextString());
                    break;
                case 3:
                    cVarB.b(o(jsonReader));
                    break;
                case 4:
                    cVarB.d(jsonReader.nextString());
                    break;
                case 5:
                    cVarB.f(jsonReader.nextString());
                    break;
                case 6:
                    cVarB.h(jsonReader.nextString());
                    break;
                case 7:
                    cVarB.i(jsonReader.nextString());
                    break;
                case 8:
                    cVarB.g(jsonReader.nextString());
                    break;
                case 9:
                    cVarB.k(jsonReader.nextInt());
                    break;
                case 10:
                    cVarB.e(jsonReader.nextString());
                    break;
                case 11:
                    cVarB.m(L(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return cVarB.a();
    }

    @o0
    private static g0.f.d.e.b K(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.e.b.a aVarA = g0.f.d.e.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("variantId")) {
                aVarA.c(jsonReader.nextString());
            } else if (strNextName.equals("rolloutId")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @o0
    private static g0.f L(@o0 JsonReader jsonReader) throws IOException {
        g0.f.b bVarA = g0.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            byte b10 = -1;
            switch (strNextName.hashCode()) {
                case -2128794476:
                    if (strNextName.equals("startedAt")) {
                        b10 = 0;
                    }
                    break;
                case -1907185581:
                    if (strNextName.equals("appQualitySessionId")) {
                        b10 = 1;
                    }
                    break;
                case -1618432855:
                    if (strNextName.equals("identifier")) {
                        b10 = 2;
                    }
                    break;
                case -1606742899:
                    if (strNextName.equals("endedAt")) {
                        b10 = 3;
                    }
                    break;
                case -1335157162:
                    if (strNextName.equals("device")) {
                        b10 = 4;
                    }
                    break;
                case -1291329255:
                    if (strNextName.equals("events")) {
                        b10 = 5;
                    }
                    break;
                case 3556:
                    if (strNextName.equals("os")) {
                        b10 = 6;
                    }
                    break;
                case 96801:
                    if (strNextName.equals("app")) {
                        b10 = 7;
                    }
                    break;
                case 3599307:
                    if (strNextName.equals("user")) {
                        b10 = 8;
                    }
                    break;
                case 286956243:
                    if (strNextName.equals("generator")) {
                        b10 = 9;
                    }
                    break;
                case 1025385094:
                    if (strNextName.equals("crashed")) {
                        b10 = 10;
                    }
                    break;
                case 2047016109:
                    if (strNextName.equals("generatorType")) {
                        b10 = com.google.common.base.c.f81822m;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    bVarA.m(jsonReader.nextLong());
                    break;
                case 1:
                    bVarA.c(jsonReader.nextString());
                    break;
                case 2:
                    bVarA.k(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case 3:
                    bVarA.f(Long.valueOf(jsonReader.nextLong()));
                    break;
                case 4:
                    bVarA.e(s(jsonReader));
                    break;
                case 5:
                    bVarA.g(p(jsonReader, new e()));
                    break;
                case 6:
                    bVarA.l(H(jsonReader));
                    break;
                case 7:
                    bVarA.b(n(jsonReader));
                    break;
                case 8:
                    bVarA.n(M(jsonReader));
                    break;
                case 9:
                    bVarA.h(jsonReader.nextString());
                    break;
                case 10:
                    bVarA.d(jsonReader.nextBoolean());
                    break;
                case 11:
                    bVarA.i(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    @o0
    private static g0.f.AbstractC0956f M(@o0 JsonReader jsonReader) throws IOException {
        g0.f.AbstractC0956f.a aVarA = g0.f.AbstractC0956f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("identifier")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @o0
    private static g0.f.a n(@o0 JsonReader jsonReader) throws IOException {
        g0.f.a.AbstractC0941a abstractC0941aA = g0.f.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC0941aA.e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0941aA.b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0941aA.c(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0941aA.h(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0941aA.f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0941aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0941aA.a();
    }

    @o0
    private static g0.a o(@o0 JsonReader jsonReader) throws IOException {
        g0.a.b bVarA = g0.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    bVarA.b(p(jsonReader, new b()));
                    break;
                case "pid":
                    bVarA.d(jsonReader.nextInt());
                    break;
                case "pss":
                    bVarA.f(jsonReader.nextLong());
                    break;
                case "rss":
                    bVarA.h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    bVarA.i(jsonReader.nextLong());
                    break;
                case "processName":
                    bVarA.e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    bVarA.g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    bVarA.j(jsonReader.nextString());
                    break;
                case "importance":
                    bVarA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    @o0
    private static <T> List<T> p(@o0 JsonReader jsonReader, @o0 a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g0.a.AbstractC0939a q(@o0 JsonReader jsonReader) throws IOException {
        g0.a.AbstractC0939a.AbstractC0940a abstractC0940aA = g0.a.AbstractC0939a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    abstractC0940aA.d(jsonReader.nextString());
                    break;
                case "arch":
                    abstractC0940aA.b(jsonReader.nextString());
                    break;
                case "buildId":
                    abstractC0940aA.c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0940aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g0.d r(@o0 JsonReader jsonReader) throws IOException {
        g0.d.a aVarA = g0.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                aVarA.b(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @o0
    private static g0.f.c s(@o0 JsonReader jsonReader) throws IOException {
        g0.f.c.a aVarA = g0.f.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "simulator":
                    aVarA.i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "ram":
                    aVarA.h(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarA.b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "model":
                    aVarA.f(jsonReader.nextString());
                    break;
                case "state":
                    aVarA.j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarA.g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g0.f.d t(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.b bVarA = g0.f.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    bVarA.c(w(jsonReader));
                    break;
                case "rollouts":
                    bVarA.e(C(jsonReader));
                    break;
                case "app":
                    bVarA.b(u(jsonReader));
                    break;
                case "log":
                    bVarA.d(A(jsonReader));
                    break;
                case "type":
                    bVarA.g(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarA.f(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    @o0
    private static g0.f.d.a u(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.a.AbstractC0943a abstractC0943aA = g0.f.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appProcessDetails":
                    abstractC0943aA.b(p(jsonReader, new d()));
                    break;
                case "background":
                    abstractC0943aA.c(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0943aA.f(x(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0943aA.g(p(jsonReader, new c()));
                    break;
                case "customAttributes":
                    abstractC0943aA.e(p(jsonReader, new c()));
                    break;
                case "uiOrientation":
                    abstractC0943aA.h(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    abstractC0943aA.d(I(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0943aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g0.f.d.a.b.AbstractC0944a v(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.a.b.AbstractC0944a.AbstractC0945a abstractC0945aA = g0.f.d.a.b.AbstractC0944a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC0945aA.c(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0945aA.d(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0945aA.f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0945aA.b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0945aA.a();
    }

    @o0
    private static g0.f.d.c w(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.c.a aVarA = g0.f.d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "batteryLevel":
                    aVarA.b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarA.e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarA.g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarA.f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @o0
    private static g0.f.d.a.b x(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.a.b.AbstractC0946b abstractC0946bA = g0.f.d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0946bA.b(o(jsonReader));
                    break;
                case "threads":
                    abstractC0946bA.f(p(jsonReader, new f()));
                    break;
                case "signal":
                    abstractC0946bA.e(D(jsonReader));
                    break;
                case "binaries":
                    abstractC0946bA.c(p(jsonReader, new g()));
                    break;
                case "exception":
                    abstractC0946bA.d(y(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0946bA.a();
    }

    @o0
    private static g0.f.d.a.b.c y(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.a.b.c.AbstractC0947a abstractC0947aA = g0.f.d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0947aA.c(p(jsonReader, new com.google.firebase.crashlytics.internal.model.serialization.a()));
                    break;
                case "reason":
                    abstractC0947aA.e(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0947aA.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0947aA.b(y(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0947aA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0947aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g0.f.d.a.b.e.AbstractC0951b z(@o0 JsonReader jsonReader) throws IOException {
        g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a abstractC0952aA = g0.f.d.a.b.e.AbstractC0951b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC0952aA.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0952aA.f(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0952aA.e(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0952aA.b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0952aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0952aA.a();
    }

    @o0
    public g0 N(@o0 String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                g0 g0VarJ = J(jsonReader);
                jsonReader.close();
                return g0VarJ;
            } finally {
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }

    @o0
    public String O(@o0 g0 g0Var) {
        return f89134a.a(g0Var);
    }

    @o0
    public g0.a j(@o0 String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                g0.a aVarO = o(jsonReader);
                jsonReader.close();
                return aVarO;
            } finally {
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }

    @o0
    public String k(@o0 g0.a aVar) {
        return f89134a.a(aVar);
    }

    @o0
    public g0.f.d l(@o0 String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                g0.f.d dVarT = t(jsonReader);
                jsonReader.close();
                return dVarT;
            } finally {
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }

    @o0
    public String m(@o0 g0.f.d dVar) {
        return f89134a.a(dVar);
    }
}