package com.google.crypto.tink.shaded.protobuf;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class RuntimeVersion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f86729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f86730b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f86731c = 28;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f86732d = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f86734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f86735g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f86736h = 28;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f86737i = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f86739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Logger f86740l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86733e = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f86738j = "";

    public static final class ProtobufRuntimeVersionException extends RuntimeException {
        public ProtobufRuntimeVersionException(String message) {
            super(message);
        }
    }

    public enum a {
        GOOGLE_INTERNAL,
        PUBLIC
    }

    static {
        a aVar = a.PUBLIC;
        f86729a = aVar;
        f86734f = aVar;
        f86739k = d(4, 28, 2, "");
        f86740l = Logger.getLogger(RuntimeVersion.class.getName());
    }

    private RuntimeVersion() {
    }

    private static boolean a() {
        String str = System.getenv("TEMORARILY_DISABLE_PROTOBUF_VERSION_CHECK");
        return str != null && str.equals("true");
    }

    public static void b(a domain, int major, int minor, int patch, String suffix, String location) {
        if (a()) {
            return;
        }
        c(domain, major, minor, patch, suffix, location);
    }

    private static void c(a domain, int major, int minor, int patch, String suffix, String location) {
        if (a()) {
            return;
        }
        String strD = d(major, minor, patch, suffix);
        if (major < 0 || minor < 0 || patch < 0) {
            throw new ProtobufRuntimeVersionException("Invalid gencode version: ".concat(strD));
        }
        a aVar = f86734f;
        if (domain != aVar) {
            throw new ProtobufRuntimeVersionException(String.format("Detected mismatched Protobuf Gencode/Runtime domains when loading %s: gencode %s, runtime %s. Cross-domain usage of Protobuf is not supported.", location, domain, aVar));
        }
        if (major != 4) {
            if (major != 3) {
                throw new ProtobufRuntimeVersionException(String.format("Detected mismatched Protobuf Gencode/Runtime major versions when loading %s: gencode %s, runtime %s. Same major version is required.", location, strD, f86739k));
            }
            f86740l.warning(String.format(" Protobuf gencode version %s is exactly one major version older than the runtime version %s at %s. Please update the gencode to avoid compatibility violations in the next runtime release.", strD, f86739k, location));
        }
        if (28 < minor || (minor == 28 && 2 < patch)) {
            throw new ProtobufRuntimeVersionException(String.format("Detected incompatible Protobuf Gencode/Runtime versions when loading %s: gencode %s, runtime %s. Runtime version cannot be older than the linked gencode version.", location, strD, f86739k));
        }
        if (28 > minor || 2 > patch) {
            f86740l.warning(String.format(" Protobuf gencode version %s is older than the runtime version %s at %s. Please avoid checked-in Protobuf gencode that can be obsolete.", strD, f86739k, location));
        }
        if (!suffix.equals("")) {
            throw new ProtobufRuntimeVersionException(String.format("Detected mismatched Protobuf Gencode/Runtime version suffixes when loading %s: gencode %s, runtime %s. Version suffixes must be the same.", location, strD, f86739k));
        }
    }

    private static String d(int major, int minor, int patch, String suffix) {
        return String.format("%d.%d.%d%s", Integer.valueOf(major), Integer.valueOf(minor), Integer.valueOf(patch), suffix);
    }
}