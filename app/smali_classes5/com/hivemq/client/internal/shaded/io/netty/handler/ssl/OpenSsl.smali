.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;
.super Ljava/lang/Object;
.source "OpenSsl.java"


# static fields
.field static final synthetic $assertionsDisabled:Z

.field static final AVAILABLE_CIPHER_SUITES:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final AVAILABLE_JAVA_CIPHER_SUITES:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final AVAILABLE_OPENSSL_CIPHER_SUITES:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final CERT:Ljava/lang/String;

.field private static final CLIENT_DEFAULT_PROTOCOLS:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field static final DEFAULT_CIPHERS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final DEFAULT_NAMED_GROUPS:[Ljava/lang/String;

.field static final EXTRA_SUPPORTED_TLS_1_3_CIPHERS:[Ljava/lang/String;

.field static final EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING:Ljava/lang/String;

.field private static final IS_BORINGSSL:Z

.field static final JAVAX_CERTIFICATE_CREATION_SUPPORTED:Z

.field private static final KEY:Ljava/lang/String;

.field static final NAMED_GROUPS:[Ljava/lang/String;

.field private static final SERVER_DEFAULT_PROTOCOLS:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field static final SUPPORTED_PROTOCOLS_SET:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final SUPPORTS_KEYMANAGER_FACTORY:Z

.field private static final SUPPORTS_OCSP:Z

.field private static final TLSV13_SUPPORTED:Z

.field private static final UNAVAILABILITY_CAUSE:Ljava/lang/Throwable;

.field private static final USE_KEYMANAGER_FACTORY:Z

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# direct methods
.method static constructor <clinit>()V
    .locals 26

    .prologue
    const-string v0, "-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->CERT:Ljava/lang/String;

    const-string v0, "-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCCBtayYNDrM3NFnkBbwTd6gaWp\na84ENvkWzWgFGtVAe5iZUChqrAPNdgnQs7Brb3cCBYRDWOlxtnaGmhhDOoRkFMucWEyuFEWUfops\nk0PxjfeRn+JJUEEO4Zt1JslKGUz7hbBD0gCyjgxni9bdLWK/l8YakuBu1dGYF/9FTyiY3QaKOW9a\nUtYdaKMs3zFC3JIW4FDuyxbxFwoBqvLelSbpRRAH4KjqWd+2LRPNqDw+COEAmrZnfBuwZGc/ZhK9\nihorqrOYddFiWn8/GuMEBkCaQsmzhhOb9cUX5+R5jHiL3OodvKid7nJ6tGJuwdpdlYudQv6sWh4x\n0q+vRVLewaaFAgMBAAECggEAP8tPJvFtTxhNJAkCloHz0D0vpDHqQBMgntlkgayqmBqLwhyb18pR\ni0qwgh7HHc7wWqOOQuSqlEnrWRrdcI6TSe8R/sErzfTQNoznKWIPYcI/hskk4sdnQ//Yn9/Jvnsv\nU/BBjOTJxtD+sQbhAl80JcA3R+5sArURQkfzzHOL/YMqzAsn5hTzp7HZCxUqBk3KaHRxV7NefeOE\nxlZuWSmxYWfbFIs4kx19/1t7h8CHQWezw+G60G2VBtSBBxDnhBWvqG6R/wpzJ3nEhPLLY9T+XIHe\nipzdMOOOUZorfIg7M+pyYPji+ZIZxIpY5OjrOzXHciAjRtr5Y7l99K1CG1LguQKBgQDrQfIMxxtZ\nvxU/1cRmUV9l7pt5bjV5R6byXq178LxPKVYNjdZ840Q0/OpZEVqaT1xKVi35ohP1QfNjxPLlHD+K\niDAR9z6zkwjIrbwPCnb5kuXy4lpwPcmmmkva25fI7qlpHtbcuQdoBdCfr/KkKaUCMPyY89LCXgEw\n5KTDj64UywKBgQCNfbO+eZLGzhiHhtNJurresCsIGWlInv322gL8CSfBMYl6eNfUTZvUDdFhPISL\nUljKWzXDrjw0ujFSPR0XhUGtiq89H+HUTuPPYv25gVXO+HTgBFZEPl4PpA+BUsSVZy0NddneyqLk\n42Wey9omY9Q8WsdNQS5cbUvy0uG6WFoX7wKBgQDZ1jpW8pa0x2bZsQsm4vo+3G5CRnZlUp+XlWt2\ndDcp5dC0xD1zbs1dc0NcLeGDOTDv9FSl7hok42iHXXq8AygjEm/QcuwwQ1nC2HxmQP5holAiUs4D\nWHM8PWs3wFYPzE459EBoKTxeaeP/uWAn+he8q7d5uWvSZlEcANs/6e77eQKBgD21Ar0hfFfj7mK8\n9E0FeRZBsqK3omkfnhcYgZC11Xa2SgT1yvs2Va2n0RcdM5kncr3eBZav2GYOhhAdwyBM55XuE/sO\neokDVutNeuZ6d5fqV96TRaRBpvgfTvvRwxZ9hvKF4Vz+9wfn/JvCwANaKmegF6ejs7pvmF3whq2k\ndrZVAoGAX5YxQ5XMTD0QbMAl7/6qp6S58xNoVdfCkmkj1ZLKaHKIjS/benkKGlySVQVPexPfnkZx\np/Vv9yyphBoudiTBS9Uog66ueLYZqpgxlM/6OhYg86Gm3U2ycvMxYjBM1NFiyze21AqAhI+HX+Ot\nmraV2/guSgDgZAhukRZzeQ2RucI=\n-----END PRIVATE KEY-----"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->KEY:Ljava/lang/String;

    .line 1
    const/4 v1, 0x1

    .line 2
    const-string v2, "com.hivemq.client.internal.shaded.io.netty.handler.ssl.openssl.useKeyManagerFactory"

    .line 4
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    move-result-object v3

    .line 10
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 12
    const-string v4, "secp384r1"

    .line 14
    const-string v5, "secp521r1"

    .line 16
    const-string v6, "x25519"

    .line 18
    const-string v7, "secp256r1"

    .line 20
    filled-new-array {v6, v7, v4, v5}, [Ljava/lang/String;

    .line 23
    move-result-object v4

    .line 24
    sput-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->DEFAULT_NAMED_GROUPS:[Ljava/lang/String;

    .line 26
    const-string v4, "com.hivemq.client.internal.shaded.io.netty.handler.ssl.noOpenSsl"

    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-static {v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 32
    move-result v4

    .line 33
    const/4 v6, 0x0

    .line 34
    if-eqz v4, :cond_0

    .line 36
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 38
    const-string v4, "OpenSSL was explicit disabled with -Dio.netty.handler.ssl.noOpenSsl=true"

    .line 40
    invoke-direct {v0, v4}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 43
    const-string v4, "netty-tcnative explicit disabled; OpenSslEngine will be unavailable."

    .line 45
    invoke-interface {v3, v4, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 48
    goto :goto_5

    .line 49
    :cond_0
    :try_start_0
    const-string v3, "com.hivemq.client.internal.shaded.io.netty.internal.tcnative.SSLContext"

    .line 51
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getClassLoader(Ljava/lang/Class;)Ljava/lang/ClassLoader;

    .line 54
    move-result-object v0

    .line 55
    invoke-static {v3, v5, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    move-object v0, v6

    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-exception v0

    .line 61
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 63
    const-string v4, "netty-tcnative not in the classpath; OpenSslEngine will be unavailable."

    .line 65
    invoke-interface {v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V

    .line 68
    :goto_0
    if-nez v0, :cond_3

    .line 70
    :try_start_1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->loadTcNative()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    :goto_1
    move-object v3, v0

    .line 74
    goto :goto_2

    .line 75
    :catchall_0
    move-exception v0

    .line 76
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 78
    const-string v4, "Failed to load netty-tcnative; OpenSslEngine will be unavailable, unless the application has already loaded the symbols by some other means. See https://netty.io/wiki/forked-tomcat-native.html for more information."

    .line 80
    invoke-interface {v3, v4, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    goto :goto_1

    .line 84
    :goto_2
    :try_start_2
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.handler.ssl.openssl.engine"

    .line 86
    invoke-static {v0, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->get(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 89
    move-result-object v0

    .line 90
    if-nez v0, :cond_1

    .line 92
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 94
    const-string v7, "Initialize netty-tcnative using engine: \'default\'"

    .line 96
    invoke-interface {v4, v7}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V

    .line 99
    goto :goto_3

    .line 100
    :catchall_1
    move-exception v0

    .line 101
    goto :goto_4

    .line 102
    :cond_1
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 104
    const-string v7, "Initialize netty-tcnative using engine: \'{}\'"

    .line 106
    invoke-interface {v4, v7, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 109
    :goto_3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->initializeTcNative(Ljava/lang/String;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 112
    move-object v0, v6

    .line 113
    goto :goto_5

    .line 114
    :goto_4
    if-nez v3, :cond_2

    .line 116
    move-object v3, v0

    .line 117
    :cond_2
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 119
    const-string v7, "Failed to initialize netty-tcnative; OpenSslEngine will be unavailable. See https://netty.io/wiki/forked-tomcat-native.html for more information."

    .line 121
    invoke-interface {v4, v7, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 124
    move-object v0, v3

    .line 125
    :cond_3
    :goto_5
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->UNAVAILABILITY_CAUSE:Ljava/lang/Throwable;

    .line 127
    const-string v3, "jdk.tls.client.protocols"

    .line 129
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->protocols(Ljava/lang/String;)Ljava/util/Set;

    .line 132
    move-result-object v3

    .line 133
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->CLIENT_DEFAULT_PROTOCOLS:Ljava/util/Set;

    .line 135
    const-string v3, "jdk.tls.server.protocols"

    .line 137
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->protocols(Ljava/lang/String;)Ljava/util/Set;

    .line 140
    move-result-object v3

    .line 141
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SERVER_DEFAULT_PROTOCOLS:Ljava/util/Set;

    .line 143
    const-string v3, ""

    .line 145
    if-nez v0, :cond_28

    .line 147
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 149
    const-string v4, "netty-tcnative using native library: {}"

    .line 151
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->versionString()Ljava/lang/String;

    .line 154
    move-result-object v7

    .line 155
    invoke-interface {v0, v4, v7}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 158
    new-instance v4, Ljava/util/ArrayList;

    .line 160
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 163
    new-instance v7, Ljava/util/LinkedHashSet;

    .line 165
    const/16 v0, 0x80

    .line 167
    invoke-direct {v7, v0}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 170
    sget-object v8, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->DEFAULT_NAMED_GROUPS:[Ljava/lang/String;

    .line 172
    array-length v9, v8

    .line 173
    new-array v9, v9, [Ljava/lang/String;

    .line 175
    move v10, v5

    .line 176
    :goto_6
    array-length v11, v8

    .line 177
    if-ge v10, v11, :cond_4

    .line 179
    aget-object v11, v8, v10

    .line 181
    invoke-static {v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/GroupsConverter;->toOpenSsl(Ljava/lang/String;)Ljava/lang/String;

    .line 184
    move-result-object v11

    .line 185
    aput-object v11, v9, v10

    .line 187
    add-int/2addr v10, v1

    .line 188
    goto :goto_6

    .line 189
    :cond_4
    const-string v10, "BoringSSL"

    .line 191
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->versionString()Ljava/lang/String;

    .line 194
    move-result-object v11

    .line 195
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    move-result v10

    .line 199
    sput-boolean v10, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->IS_BORINGSSL:Z

    .line 201
    if-eqz v10, :cond_6

    .line 203
    const-string v3, "TLS_AES_256_GCM_SHA384"

    .line 205
    const-string v10, "TLS_CHACHA20_POLY1305_SHA256"

    .line 207
    const-string v11, "TLS_AES_128_GCM_SHA256"

    .line 209
    filled-new-array {v11, v3, v10}, [Ljava/lang/String;

    .line 212
    move-result-object v3

    .line 213
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS:[Ljava/lang/String;

    .line 215
    new-instance v10, Ljava/lang/StringBuilder;

    .line 217
    invoke-direct {v10, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 220
    array-length v0, v3

    .line 221
    move v11, v5

    .line 222
    :goto_7
    if-ge v11, v0, :cond_5

    .line 224
    aget-object v12, v3, v11

    .line 226
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    const-string v12, ":"

    .line 231
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    add-int/2addr v11, v1

    .line 235
    goto :goto_7

    .line 236
    :cond_5
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->length()I

    .line 239
    move-result v0

    .line 240
    sub-int/2addr v0, v1

    .line 241
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 244
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    move-result-object v0

    .line 248
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING:Ljava/lang/String;

    .line 250
    goto :goto_8

    .line 251
    :cond_6
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    .line 253
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS:[Ljava/lang/String;

    .line 255
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING:Ljava/lang/String;

    .line 257
    :goto_8
    const/16 v0, 0x3f

    .line 259
    :try_start_3
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->make(II)J

    .line 262
    move-result-wide v10
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_a

    .line 263
    :try_start_4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;->JDK:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;

    .line 265
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;->isTlsv13Supported(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;)Z

    .line 268
    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_16

    .line 269
    if-eqz v0, :cond_a

    .line 271
    :try_start_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 273
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 276
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->TLSV13_CIPHERS:Ljava/util/Set;

    .line 278
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 281
    move-result-object v3

    .line 282
    :cond_7
    :goto_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 285
    move-result v12

    .line 286
    if-eqz v12, :cond_8

    .line 288
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 291
    move-result-object v12

    .line 292
    check-cast v12, Ljava/lang/String;

    .line 294
    sget-boolean v13, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->IS_BORINGSSL:Z

    .line 296
    invoke-static {v12, v13}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter;->toOpenSsl(Ljava/lang/String;Z)Ljava/lang/String;

    .line 299
    move-result-object v12

    .line 300
    if-eqz v12, :cond_7

    .line 302
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    const/16 v12, 0x3a

    .line 307
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 310
    goto :goto_9

    .line 311
    :catchall_2
    move-exception v0

    .line 312
    move v2, v5

    .line 313
    move v3, v2

    .line 314
    move/from16 v20, v3

    .line 316
    move/from16 v25, v20

    .line 318
    goto/16 :goto_20

    .line 320
    :cond_8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 323
    move-result v3

    .line 324
    if-nez v3, :cond_9

    .line 326
    move v0, v5

    .line 327
    goto :goto_a

    .line 328
    :cond_9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 331
    move-result v3

    .line 332
    sub-int/2addr v3, v1

    .line 333
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 336
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 339
    move-result-object v0

    .line 340
    invoke-static {v10, v11, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setCipherSuite(JLjava/lang/String;Z)Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 343
    move v0, v1

    .line 344
    :goto_a
    move v3, v0

    .line 345
    goto :goto_b

    .line 346
    :catch_1
    :cond_a
    move v3, v5

    .line 347
    :goto_b
    :try_start_6
    const-string v0, "ALL"

    .line 349
    invoke-static {v10, v11, v0, v5}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setCipherSuite(JLjava/lang/String;Z)Z

    .line 352
    invoke-static {v10, v11, v1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->newSSL(JZ)J

    .line 355
    move-result-wide v12
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_15

    .line 356
    const-wide/16 v18, 0x0

    .line 358
    :try_start_7
    invoke-static {v12, v13}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->getCiphers(J)[Ljava/lang/String;

    .line 361
    move-result-object v0

    .line 362
    array-length v14, v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_14

    .line 363
    move v15, v5

    .line 364
    :goto_c
    if-ge v15, v14, :cond_d

    .line 366
    move/from16 v20, v5

    .line 368
    :try_start_8
    aget-object v5, v0, v15

    .line 370
    if-eqz v5, :cond_c

    .line 372
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 375
    move-result v16

    .line 376
    if-nez v16, :cond_c

    .line 378
    invoke-interface {v7, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 381
    move-result v16

    .line 382
    if-nez v16, :cond_c

    .line 384
    if-nez v3, :cond_b

    .line 386
    invoke-static {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->isTLSv13Cipher(Ljava/lang/String;)Z

    .line 389
    move-result v16

    .line 390
    if-eqz v16, :cond_b

    .line 392
    goto :goto_e

    .line 393
    :catchall_3
    move-exception v0

    .line 394
    :goto_d
    move-wide/from16 v5, v18

    .line 396
    move-wide v14, v5

    .line 397
    move-wide/from16 v16, v14

    .line 399
    move-wide/from16 v21, v16

    .line 401
    move/from16 v2, v20

    .line 403
    move/from16 v25, v2

    .line 405
    goto/16 :goto_1f

    .line 407
    :cond_b
    invoke-interface {v7, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 410
    :cond_c
    :goto_e
    add-int/2addr v15, v1

    .line 411
    move/from16 v5, v20

    .line 413
    goto :goto_c

    .line 414
    :cond_d
    move/from16 v20, v5

    .line 416
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->IS_BORINGSSL:Z

    .line 418
    if-eqz v0, :cond_e

    .line 420
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS:[Ljava/lang/String;

    .line 422
    invoke-static {v7, v5}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 425
    const-string v5, "AEAD-AES128-GCM-SHA256"

    .line 427
    const-string v14, "AEAD-AES256-GCM-SHA384"

    .line 429
    const-string v15, "AEAD-CHACHA20-POLY1305-SHA256"

    .line 431
    filled-new-array {v5, v14, v15}, [Ljava/lang/String;

    .line 434
    move-result-object v5

    .line 435
    invoke-static {v7, v5}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 438
    :cond_e
    const-string v5, "-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCCBtayYNDrM3NFnkBbwTd6gaWp\na84ENvkWzWgFGtVAe5iZUChqrAPNdgnQs7Brb3cCBYRDWOlxtnaGmhhDOoRkFMucWEyuFEWUfops\nk0PxjfeRn+JJUEEO4Zt1JslKGUz7hbBD0gCyjgxni9bdLWK/l8YakuBu1dGYF/9FTyiY3QaKOW9a\nUtYdaKMs3zFC3JIW4FDuyxbxFwoBqvLelSbpRRAH4KjqWd+2LRPNqDw+COEAmrZnfBuwZGc/ZhK9\nihorqrOYddFiWn8/GuMEBkCaQsmzhhOb9cUX5+R5jHiL3OodvKid7nJ6tGJuwdpdlYudQv6sWh4x\n0q+vRVLewaaFAgMBAAECggEAP8tPJvFtTxhNJAkCloHz0D0vpDHqQBMgntlkgayqmBqLwhyb18pR\ni0qwgh7HHc7wWqOOQuSqlEnrWRrdcI6TSe8R/sErzfTQNoznKWIPYcI/hskk4sdnQ//Yn9/Jvnsv\nU/BBjOTJxtD+sQbhAl80JcA3R+5sArURQkfzzHOL/YMqzAsn5hTzp7HZCxUqBk3KaHRxV7NefeOE\nxlZuWSmxYWfbFIs4kx19/1t7h8CHQWezw+G60G2VBtSBBxDnhBWvqG6R/wpzJ3nEhPLLY9T+XIHe\nipzdMOOOUZorfIg7M+pyYPji+ZIZxIpY5OjrOzXHciAjRtr5Y7l99K1CG1LguQKBgQDrQfIMxxtZ\nvxU/1cRmUV9l7pt5bjV5R6byXq178LxPKVYNjdZ840Q0/OpZEVqaT1xKVi35ohP1QfNjxPLlHD+K\niDAR9z6zkwjIrbwPCnb5kuXy4lpwPcmmmkva25fI7qlpHtbcuQdoBdCfr/KkKaUCMPyY89LCXgEw\n5KTDj64UywKBgQCNfbO+eZLGzhiHhtNJurresCsIGWlInv322gL8CSfBMYl6eNfUTZvUDdFhPISL\nUljKWzXDrjw0ujFSPR0XhUGtiq89H+HUTuPPYv25gVXO+HTgBFZEPl4PpA+BUsSVZy0NddneyqLk\n42Wey9omY9Q8WsdNQS5cbUvy0uG6WFoX7wKBgQDZ1jpW8pa0x2bZsQsm4vo+3G5CRnZlUp+XlWt2\ndDcp5dC0xD1zbs1dc0NcLeGDOTDv9FSl7hok42iHXXq8AygjEm/QcuwwQ1nC2HxmQP5holAiUs4D\nWHM8PWs3wFYPzE459EBoKTxeaeP/uWAn+he8q7d5uWvSZlEcANs/6e77eQKBgD21Ar0hfFfj7mK8\n9E0FeRZBsqK3omkfnhcYgZC11Xa2SgT1yvs2Va2n0RcdM5kncr3eBZav2GYOhhAdwyBM55XuE/sO\neokDVutNeuZ6d5fqV96TRaRBpvgfTvvRwxZ9hvKF4Vz+9wfn/JvCwANaKmegF6ejs7pvmF3whq2k\ndrZVAoGAX5YxQ5XMTD0QbMAl7/6qp6S58xNoVdfCkmkj1ZLKaHKIjS/benkKGlySVQVPexPfnkZx\np/Vv9yyphBoudiTBS9Uog66ueLYZqpgxlM/6OhYg86Gm3U2ycvMxYjBM1NFiyze21AqAhI+HX+Ot\nmraV2/guSgDgZAhukRZzeQ2RucI=\n-----END PRIVATE KEY-----"

    .line 440
    sget-object v14, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->US_ASCII:Ljava/nio/charset/Charset;

    .line 442
    invoke-virtual {v5, v14}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 445
    move-result-object v5

    .line 446
    invoke-static {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->valueOf([B)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    .line 449
    move-result-object v5
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 450
    :try_start_9
    invoke-static {v10, v11, v6}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setCertificateCallback(JLcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/CertificateCallback;)V

    .line 453
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->selfSignedCertificate()Ljava/security/cert/X509Certificate;

    .line 456
    move-result-object v14

    .line 457
    sget-object v15, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 459
    filled-new-array {v14}, [Ljava/security/cert/X509Certificate;

    .line 462
    move-result-object v14

    .line 463
    invoke-static {v15, v14}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->toBIO(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;[Ljava/security/cert/X509Certificate;)J

    .line 466
    move-result-wide v21
    :try_end_9
    .catch Ljava/lang/Error; {:try_start_9 .. :try_end_9} :catch_8
    .catchall {:try_start_9 .. :try_end_9} :catchall_e

    .line 467
    :try_start_a
    invoke-static/range {v21 .. v22}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->parseX509Chain(J)J

    .line 470
    move-result-wide v14
    :try_end_a
    .catch Ljava/lang/Error; {:try_start_a .. :try_end_a} :catch_7
    .catchall {:try_start_a .. :try_end_a} :catchall_d

    .line 471
    :try_start_b
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;

    .line 473
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;

    .line 476
    move-result-object v6
    :try_end_b
    .catch Ljava/lang/Error; {:try_start_b .. :try_end_b} :catch_6
    .catchall {:try_start_b .. :try_end_b} :catchall_c

    .line 477
    move-object/from16 v24, v5

    .line 479
    :try_start_c
    invoke-static {v1, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->toBIO(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;)J

    .line 482
    move-result-wide v5
    :try_end_c
    .catch Ljava/lang/Error; {:try_start_c .. :try_end_c} :catch_5
    .catchall {:try_start_c .. :try_end_c} :catchall_b

    .line 483
    const/4 v1, 0x0

    .line 484
    :try_start_d
    invoke-static {v5, v6, v1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->parsePrivateKey(JLjava/lang/String;)J

    .line 487
    move-result-wide v16
    :try_end_d
    .catch Ljava/lang/Error; {:try_start_d .. :try_end_d} :catch_4
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 488
    :try_start_e
    invoke-static/range {v12 .. v17}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->setKeyMaterial(JJJ)V
    :try_end_e
    .catch Ljava/lang/Error; {:try_start_e .. :try_end_e} :catch_3
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 491
    :try_start_f
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->contains(Ljava/lang/String;)Z

    .line 494
    move-result v1

    .line 495
    if-nez v0, :cond_f

    .line 497
    move v0, v1

    .line 498
    const/4 v1, 0x1

    .line 499
    invoke-static {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 502
    move-result v2
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_4

    .line 503
    if-eqz v0, :cond_11

    .line 505
    :try_start_10
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 507
    const-string v1, "System property \'io.netty.handler.ssl.openssl.useKeyManagerFactory\' is deprecated and so will be ignored in the future"

    .line 509
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    .line 512
    goto :goto_11

    .line 513
    :catchall_4
    move/from16 v2, v20

    .line 515
    goto :goto_10

    .line 516
    :cond_f
    move v0, v1

    .line 517
    if-eqz v0, :cond_10

    .line 519
    :try_start_11
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 521
    const-string v1, "System property \'io.netty.handler.ssl.openssl.useKeyManagerFactory\' is deprecated and will be ignored when using BoringSSL"

    .line 523
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    .line 526
    goto :goto_f

    .line 527
    :catchall_5
    const/4 v2, 0x1

    .line 528
    goto :goto_10

    .line 529
    :cond_10
    :goto_f
    const/4 v2, 0x1

    .line 530
    goto :goto_11

    .line 531
    :catchall_6
    :goto_10
    :try_start_12
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 533
    const-string v1, "Failed to get useKeyManagerFactory system property."

    .line 535
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V
    :try_end_12
    .catch Ljava/lang/Error; {:try_start_12 .. :try_end_12} :catch_2
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    .line 538
    :cond_11
    :goto_11
    :try_start_13
    invoke-interface/range {v24 .. v24}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_7

    .line 541
    const/16 v25, 0x1

    .line 543
    goto/16 :goto_17

    .line 545
    :catchall_7
    move-exception v0

    .line 546
    const/16 v25, 0x1

    .line 548
    goto/16 :goto_1f

    .line 550
    :catchall_8
    move-exception v0

    .line 551
    const/16 v25, 0x1

    .line 553
    goto/16 :goto_1e

    .line 555
    :catch_2
    const/4 v1, 0x1

    .line 556
    goto/16 :goto_16

    .line 558
    :catchall_9
    move-exception v0

    .line 559
    :goto_12
    move/from16 v2, v20

    .line 561
    move/from16 v25, v2

    .line 563
    goto/16 :goto_1e

    .line 565
    :catch_3
    :goto_13
    move/from16 v1, v20

    .line 567
    move v2, v1

    .line 568
    goto :goto_16

    .line 569
    :catchall_a
    move-exception v0

    .line 570
    move-wide/from16 v16, v18

    .line 572
    goto :goto_12

    .line 573
    :catch_4
    move-wide/from16 v16, v18

    .line 575
    goto :goto_13

    .line 576
    :catchall_b
    move-exception v0

    .line 577
    :goto_14
    move-wide/from16 v5, v18

    .line 579
    move-wide/from16 v16, v5

    .line 581
    goto :goto_12

    .line 582
    :catch_5
    :goto_15
    move-wide/from16 v5, v18

    .line 584
    move-wide/from16 v16, v5

    .line 586
    goto :goto_13

    .line 587
    :catchall_c
    move-exception v0

    .line 588
    move-object/from16 v24, v5

    .line 590
    goto :goto_14

    .line 591
    :catch_6
    move-object/from16 v24, v5

    .line 593
    goto :goto_15

    .line 594
    :catchall_d
    move-exception v0

    .line 595
    move-object/from16 v24, v5

    .line 597
    move-wide/from16 v5, v18

    .line 599
    move-wide v14, v5

    .line 600
    move-wide/from16 v16, v14

    .line 602
    goto :goto_12

    .line 603
    :catch_7
    move-object/from16 v24, v5

    .line 605
    move-wide/from16 v5, v18

    .line 607
    move-wide v14, v5

    .line 608
    move-wide/from16 v16, v14

    .line 610
    goto :goto_13

    .line 611
    :catchall_e
    move-exception v0

    .line 612
    move-object/from16 v24, v5

    .line 614
    move-wide/from16 v5, v18

    .line 616
    move-wide v14, v5

    .line 617
    move-wide/from16 v16, v14

    .line 619
    move-wide/from16 v21, v16

    .line 621
    goto :goto_12

    .line 622
    :catch_8
    move-object/from16 v24, v5

    .line 624
    move-wide/from16 v5, v18

    .line 626
    move-wide v14, v5

    .line 627
    move-wide/from16 v16, v14

    .line 629
    move-wide/from16 v21, v16

    .line 631
    goto :goto_13

    .line 632
    :goto_16
    :try_start_14
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_13

    .line 634
    move/from16 v25, v1

    .line 636
    :try_start_15
    const-string v1, "KeyManagerFactory not supported."

    .line 638
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_12

    .line 641
    :try_start_16
    invoke-interface/range {v24 .. v24}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_11

    .line 644
    :goto_17
    :try_start_17
    invoke-static {v12, v13}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freeSSL(J)V

    .line 647
    cmp-long v0, v21, v18

    .line 649
    if-eqz v0, :cond_12

    .line 651
    invoke-static/range {v21 .. v22}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freeBIO(J)V

    .line 654
    goto :goto_18

    .line 655
    :catchall_f
    move-exception v0

    .line 656
    goto/16 :goto_20

    .line 658
    :cond_12
    :goto_18
    cmp-long v0, v5, v18

    .line 660
    if-eqz v0, :cond_13

    .line 662
    invoke-static {v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freeBIO(J)V

    .line 665
    :cond_13
    cmp-long v0, v14, v18

    .line 667
    if-eqz v0, :cond_14

    .line 669
    invoke-static {v14, v15}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freeX509Chain(J)V

    .line 672
    :cond_14
    cmp-long v0, v16, v18

    .line 674
    if-eqz v0, :cond_15

    .line 676
    invoke-static/range {v16 .. v17}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freePrivateKey(J)V

    .line 679
    :cond_15
    const-string v0, "jdk.tls.namedGroups"

    .line 681
    const/4 v1, 0x0

    .line 682
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->get(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 685
    move-result-object v0

    .line 686
    if-eqz v0, :cond_1a

    .line 688
    const-string v1, ","

    .line 690
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 693
    move-result-object v0

    .line 694
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 696
    array-length v5, v0

    .line 697
    invoke-direct {v1, v5}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 700
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 702
    array-length v6, v0

    .line 703
    invoke-direct {v5, v6}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 706
    new-instance v6, Ljava/util/LinkedHashSet;

    .line 708
    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    .line 711
    array-length v12, v0

    .line 712
    move/from16 v13, v20

    .line 714
    :goto_19
    if-ge v13, v12, :cond_17

    .line 716
    aget-object v14, v0, v13

    .line 718
    invoke-static {v14}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/GroupsConverter;->toOpenSsl(Ljava/lang/String;)Ljava/lang/String;

    .line 721
    move-result-object v15

    .line 722
    move-object/from16 v16, v0

    .line 724
    filled-new-array {v15}, [Ljava/lang/String;

    .line 727
    move-result-object v0

    .line 728
    invoke-static {v10, v11, v0}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setCurvesList(J[Ljava/lang/String;)Z

    .line 731
    move-result v0

    .line 732
    if-eqz v0, :cond_16

    .line 734
    invoke-interface {v5, v15}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 737
    invoke-interface {v1, v14}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 740
    :goto_1a
    const/16 v23, 0x1

    .line 742
    goto :goto_1b

    .line 743
    :cond_16
    invoke-interface {v6, v14}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 746
    goto :goto_1a

    .line 747
    :goto_1b
    add-int/lit8 v13, v13, 0x1

    .line 749
    move-object/from16 v0, v16

    .line 751
    goto :goto_19

    .line 752
    :cond_17
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 755
    move-result v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_f

    .line 756
    if-eqz v0, :cond_18

    .line 758
    :try_start_18
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 760
    const-string v1, "All configured namedGroups are not supported: {}. Use default: {}."

    .line 762
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    .line 764
    invoke-interface {v6, v5}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 767
    move-result-object v5

    .line 768
    invoke-static {v5}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 771
    move-result-object v5

    .line 772
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->DEFAULT_NAMED_GROUPS:[Ljava/lang/String;

    .line 774
    invoke-static {v6}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 777
    move-result-object v6

    .line 778
    invoke-interface {v0, v1, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_10

    .line 781
    goto :goto_1d

    .line 782
    :catchall_10
    move-exception v0

    .line 783
    move-object v8, v9

    .line 784
    goto/16 :goto_20

    .line 786
    :cond_18
    :try_start_19
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    .line 788
    invoke-interface {v1, v0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 791
    move-result-object v1

    .line 792
    check-cast v1, [Ljava/lang/String;

    .line 794
    invoke-interface {v6}, Ljava/util/Set;->isEmpty()Z

    .line 797
    move-result v9

    .line 798
    if-eqz v9, :cond_19

    .line 800
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 802
    const-string v9, "Using configured namedGroups -D \'jdk.tls.namedGroup\': {} "

    .line 804
    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 807
    move-result-object v1

    .line 808
    invoke-interface {v6, v9, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;Ljava/lang/Object;)V

    .line 811
    goto :goto_1c

    .line 812
    :cond_19
    sget-object v9, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 814
    const-string v12, "Using supported configured namedGroups: {}. Unsupported namedGroups: {}. "

    .line 816
    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 819
    move-result-object v1

    .line 820
    invoke-interface {v6, v0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 823
    move-result-object v6

    .line 824
    invoke-static {v6}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 827
    move-result-object v6

    .line 828
    invoke-interface {v9, v12, v1, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 831
    :goto_1c
    invoke-interface {v5, v0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 834
    move-result-object v0

    .line 835
    move-object v9, v0

    .line 836
    check-cast v9, [Ljava/lang/String;
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_f

    .line 838
    :cond_1a
    :goto_1d
    move-object v8, v9

    .line 839
    :try_start_1a
    invoke-static {v10, v11}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->free(J)I
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_9

    .line 842
    goto :goto_22

    .line 843
    :catch_9
    move-exception v0

    .line 844
    goto :goto_21

    .line 845
    :catchall_11
    move-exception v0

    .line 846
    goto :goto_1f

    .line 847
    :catchall_12
    move-exception v0

    .line 848
    goto :goto_1e

    .line 849
    :catchall_13
    move-exception v0

    .line 850
    move/from16 v25, v1

    .line 852
    :goto_1e
    :try_start_1b
    invoke-interface/range {v24 .. v24}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 855
    throw v0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_11

    .line 856
    :catchall_14
    move-exception v0

    .line 857
    move/from16 v20, v5

    .line 859
    goto/16 :goto_d

    .line 861
    :goto_1f
    :try_start_1c
    invoke-static {v12, v13}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freeSSL(J)V

    .line 864
    cmp-long v1, v21, v18

    .line 866
    if-eqz v1, :cond_1b

    .line 868
    invoke-static/range {v21 .. v22}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freeBIO(J)V

    .line 871
    :cond_1b
    cmp-long v1, v5, v18

    .line 873
    if-eqz v1, :cond_1c

    .line 875
    invoke-static {v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freeBIO(J)V

    .line 878
    :cond_1c
    cmp-long v1, v14, v18

    .line 880
    if-eqz v1, :cond_1d

    .line 882
    invoke-static {v14, v15}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freeX509Chain(J)V

    .line 885
    :cond_1d
    cmp-long v1, v16, v18

    .line 887
    if-eqz v1, :cond_1e

    .line 889
    invoke-static/range {v16 .. v17}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freePrivateKey(J)V

    .line 892
    :cond_1e
    throw v0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_f

    .line 893
    :catchall_15
    move-exception v0

    .line 894
    move/from16 v20, v5

    .line 896
    move/from16 v2, v20

    .line 898
    move/from16 v25, v2

    .line 900
    goto :goto_20

    .line 901
    :catchall_16
    move-exception v0

    .line 902
    move/from16 v20, v5

    .line 904
    move/from16 v2, v20

    .line 906
    move v3, v2

    .line 907
    move/from16 v25, v3

    .line 909
    :goto_20
    :try_start_1d
    invoke-static {v10, v11}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->free(J)I

    .line 912
    throw v0
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_9

    .line 913
    :catch_a
    move-exception v0

    .line 914
    move/from16 v20, v5

    .line 916
    move/from16 v2, v20

    .line 918
    move v3, v2

    .line 919
    move/from16 v25, v3

    .line 921
    :goto_21
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 923
    const-string v5, "Failed to get the list of available OpenSSL cipher suites."

    .line 925
    invoke-interface {v1, v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 928
    :goto_22
    sput-object v8, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->NAMED_GROUPS:[Ljava/lang/String;

    .line 930
    invoke-static {v7}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 933
    move-result-object v0

    .line 934
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_OPENSSL_CIPHER_SUITES:Ljava/util/Set;

    .line 936
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 938
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 941
    move-result v5

    .line 942
    const/4 v6, 0x2

    .line 943
    mul-int/2addr v5, v6

    .line 944
    invoke-direct {v1, v5}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 947
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 950
    move-result-object v0

    .line 951
    :goto_23
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 954
    move-result v5

    .line 955
    if-eqz v5, :cond_20

    .line 957
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 960
    move-result-object v5

    .line 961
    check-cast v5, Ljava/lang/String;

    .line 963
    invoke-static {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->isTLSv13Cipher(Ljava/lang/String;)Z

    .line 966
    move-result v7

    .line 967
    if-nez v7, :cond_1f

    .line 969
    const-string v7, "TLS"

    .line 971
    invoke-static {v5, v7}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter;->toJava(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 974
    move-result-object v7

    .line 975
    invoke-interface {v1, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 978
    const-string v7, "SSL"

    .line 980
    invoke-static {v5, v7}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter;->toJava(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 983
    move-result-object v5

    .line 984
    invoke-interface {v1, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 987
    goto :goto_23

    .line 988
    :cond_1f
    invoke-interface {v1, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 991
    goto :goto_23

    .line 992
    :cond_20
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->DEFAULT_CIPHER_SUITES:[Ljava/lang/String;

    .line 994
    invoke-static {v1, v4, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->addIfSupported(Ljava/util/Set;Ljava/util/List;[Ljava/lang/String;)V

    .line 997
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->TLSV13_CIPHER_SUITES:[Ljava/lang/String;

    .line 999
    invoke-static {v1, v4, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->addIfSupported(Ljava/util/Set;Ljava/util/List;[Ljava/lang/String;)V

    .line 1002
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS:[Ljava/lang/String;

    .line 1004
    invoke-static {v1, v4, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->addIfSupported(Ljava/util/Set;Ljava/util/List;[Ljava/lang/String;)V

    .line 1007
    invoke-static {v4, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->useFallbackCiphersIfDefaultIsEmpty(Ljava/util/List;Ljava/lang/Iterable;)V

    .line 1010
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 1013
    move-result-object v0

    .line 1014
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->DEFAULT_CIPHERS:Ljava/util/List;

    .line 1016
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 1019
    move-result-object v1

    .line 1020
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_JAVA_CIPHER_SUITES:Ljava/util/Set;

    .line 1022
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 1024
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_OPENSSL_CIPHER_SUITES:Ljava/util/Set;

    .line 1026
    invoke-interface {v5}, Ljava/util/Set;->size()I

    .line 1029
    move-result v7

    .line 1030
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 1033
    move-result v8

    .line 1034
    add-int/2addr v8, v7

    .line 1035
    invoke-direct {v4, v8}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 1038
    invoke-interface {v4, v5}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 1041
    invoke-interface {v4, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 1044
    sput-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_CIPHER_SUITES:Ljava/util/Set;

    .line 1046
    sput-boolean v25, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SUPPORTS_KEYMANAGER_FACTORY:Z

    .line 1048
    sput-boolean v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->USE_KEYMANAGER_FACTORY:Z

    .line 1050
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 1052
    const/4 v2, 0x6

    .line 1053
    invoke-direct {v1, v2}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 1056
    const-string v2, "SSLv2Hello"

    .line 1058
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1061
    sget v2, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_OP_NO_SSLv2:I

    .line 1063
    const/4 v4, 0x1

    .line 1064
    invoke-static {v4, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->doesSupportProtocol(II)Z

    .line 1067
    move-result v2

    .line 1068
    if-eqz v2, :cond_21

    .line 1070
    const-string v2, "SSLv2"

    .line 1072
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1075
    :cond_21
    sget v2, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_OP_NO_SSLv3:I

    .line 1077
    invoke-static {v6, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->doesSupportProtocol(II)Z

    .line 1080
    move-result v2

    .line 1081
    if-eqz v2, :cond_22

    .line 1083
    const-string v2, "SSLv3"

    .line 1085
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1088
    :cond_22
    const/4 v2, 0x4

    .line 1089
    sget v4, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_OP_NO_TLSv1:I

    .line 1091
    invoke-static {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->doesSupportProtocol(II)Z

    .line 1094
    move-result v2

    .line 1095
    if-eqz v2, :cond_23

    .line 1097
    const-string v2, "TLSv1"

    .line 1099
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1102
    :cond_23
    const/16 v2, 0x8

    .line 1104
    sget v4, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_OP_NO_TLSv1_1:I

    .line 1106
    invoke-static {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->doesSupportProtocol(II)Z

    .line 1109
    move-result v2

    .line 1110
    if-eqz v2, :cond_24

    .line 1112
    const-string v2, "TLSv1.1"

    .line 1114
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1117
    :cond_24
    const/16 v2, 0x10

    .line 1119
    sget v4, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_OP_NO_TLSv1_2:I

    .line 1121
    invoke-static {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->doesSupportProtocol(II)Z

    .line 1124
    move-result v2

    .line 1125
    if-eqz v2, :cond_25

    .line 1127
    const-string v2, "TLSv1.2"

    .line 1129
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1132
    :cond_25
    if-eqz v3, :cond_26

    .line 1134
    const/16 v2, 0x20

    .line 1136
    sget v3, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_OP_NO_TLSv1_3:I

    .line 1138
    invoke-static {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->doesSupportProtocol(II)Z

    .line 1141
    move-result v2

    .line 1142
    if-eqz v2, :cond_26

    .line 1144
    const-string v2, "TLSv1.3"

    .line 1146
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1149
    const/16 v23, 0x1

    .line 1151
    sput-boolean v23, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->TLSV13_SUPPORTED:Z

    .line 1153
    goto :goto_24

    .line 1154
    :cond_26
    const/16 v23, 0x1

    .line 1156
    sput-boolean v20, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->TLSV13_SUPPORTED:Z

    .line 1158
    :goto_24
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 1161
    move-result-object v1

    .line 1162
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SUPPORTED_PROTOCOLS_SET:Ljava/util/Set;

    .line 1164
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->doesSupportOcsp()Z

    .line 1167
    move-result v2

    .line 1168
    sput-boolean v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SUPPORTS_OCSP:Z

    .line 1170
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 1172
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 1175
    move-result v3

    .line 1176
    if-eqz v3, :cond_27

    .line 1178
    const-string v3, "Supported protocols (OpenSSL): {} "

    .line 1180
    invoke-interface {v2, v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1183
    const-string v1, "Default cipher suites (OpenSSL): {}"

    .line 1185
    invoke-interface {v2, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1188
    :cond_27
    :try_start_1e
    const-string v0, "-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----"

    .line 1190
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->US_ASCII:Ljava/nio/charset/Charset;

    .line 1192
    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1195
    move-result-object v0

    .line 1196
    invoke-static {v0}, Ljavax/security/cert/X509Certificate;->getInstance([B)Ljavax/security/cert/X509Certificate;
    :try_end_1e
    .catch Ljavax/security/cert/CertificateException; {:try_start_1e .. :try_end_1e} :catch_b

    .line 1199
    move/from16 v1, v23

    .line 1201
    goto :goto_25

    .line 1202
    :catch_b
    move/from16 v1, v20

    .line 1204
    :goto_25
    sput-boolean v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->JAVAX_CERTIFICATE_CREATION_SUPPORTED:Z

    .line 1206
    goto :goto_26

    .line 1207
    :cond_28
    move/from16 v20, v5

    .line 1209
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 1211
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->DEFAULT_CIPHERS:Ljava/util/List;

    .line 1213
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 1215
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_OPENSSL_CIPHER_SUITES:Ljava/util/Set;

    .line 1217
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_JAVA_CIPHER_SUITES:Ljava/util/Set;

    .line 1219
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_CIPHER_SUITES:Ljava/util/Set;

    .line 1221
    sput-boolean v20, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SUPPORTS_KEYMANAGER_FACTORY:Z

    .line 1223
    sput-boolean v20, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->USE_KEYMANAGER_FACTORY:Z

    .line 1225
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SUPPORTED_PROTOCOLS_SET:Ljava/util/Set;

    .line 1227
    sput-boolean v20, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SUPPORTS_OCSP:Z

    .line 1229
    sput-boolean v20, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->TLSV13_SUPPORTED:Z

    .line 1231
    sput-boolean v20, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->IS_BORINGSSL:Z

    .line 1233
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    .line 1235
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS:[Ljava/lang/String;

    .line 1237
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING:Ljava/lang/String;

    .line 1239
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->DEFAULT_NAMED_GROUPS:[Ljava/lang/String;

    .line 1241
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->NAMED_GROUPS:[Ljava/lang/String;

    .line 1243
    sput-boolean v20, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->JAVAX_CERTIFICATE_CREATION_SUPPORTED:Z

    .line 1245
    :goto_26
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static availableCipherSuites()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->availableOpenSslCipherSuites()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static availableJavaCipherSuites()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_JAVA_CIPHER_SUITES:Ljava/util/Set;

    .line 3
    return-object v0
.end method

.method public static availableOpenSslCipherSuites()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_OPENSSL_CIPHER_SUITES:Ljava/util/Set;

    .line 3
    return-object v0
.end method

.method static checkTls13Ciphers(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;Ljava/lang/String;)Ljava/lang/String;
    .locals 10

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->IS_BORINGSSL:Z

    .line 3
    if-eqz v0, :cond_5

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_5

    .line 11
    new-instance v0, Ljava/util/HashSet;

    .line 13
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS:[Ljava/lang/String;

    .line 15
    array-length v2, v1

    .line 16
    invoke-direct {v0, v2}, Ljava/util/HashSet;-><init>(I)V

    .line 19
    invoke-static {v0, v1}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 22
    const-string v1, ":"

    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 27
    move-result-object v2

    .line 28
    array-length v3, v2

    .line 29
    const/4 v4, 0x0

    .line 30
    move v5, v4

    .line 31
    :goto_0
    const-string v6, "TLS"

    .line 33
    const/4 v7, 0x1

    .line 34
    if-ge v5, v3, :cond_2

    .line 36
    aget-object v8, v2, v5

    .line 38
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 41
    move-result v9

    .line 42
    if-eqz v9, :cond_0

    .line 44
    :goto_1
    move v2, v7

    .line 45
    goto :goto_2

    .line 46
    :cond_0
    invoke-virtual {v0, v8}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 49
    move-result v9

    .line 50
    if-nez v9, :cond_1

    .line 52
    invoke-static {v8, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter;->toJava(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    move-result-object v8

    .line 56
    invoke-virtual {v0, v8}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 59
    move-result v8

    .line 60
    if-nez v8, :cond_1

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    move v2, v4

    .line 67
    :goto_2
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 70
    move-result v0

    .line 71
    xor-int/2addr v0, v7

    .line 72
    or-int/2addr v0, v2

    .line 73
    if-eqz v0, :cond_5

    .line 75
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isInfoEnabled()Z

    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 81
    new-instance v0, Ljava/lang/StringBuilder;

    .line 83
    const/16 v2, 0x80

    .line 85
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 88
    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 91
    move-result-object p1

    .line 92
    array-length v2, p1

    .line 93
    :goto_3
    if-ge v4, v2, :cond_3

    .line 95
    aget-object v3, p1, v4

    .line 97
    invoke-static {v3, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter;->toJava(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    add-int/lit8 v4, v4, 0x1

    .line 109
    goto :goto_3

    .line 110
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 113
    move-result p1

    .line 114
    sub-int/2addr p1, v7

    .line 115
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 118
    const-string p1, "BoringSSL doesn\'t allow to enable or disable TLSv1.3 ciphers explicitly. Provided TLSv1.3 ciphers: \'{}\', default TLSv1.3 ciphers that will be used: \'{}\'."

    .line 120
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING:Ljava/lang/String;

    .line 122
    invoke-interface {p0, p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    :cond_4
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING:Ljava/lang/String;

    .line 127
    return-object p0

    .line 128
    :cond_5
    return-object p1
.end method

.method static defaultProtocols(Z)[Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->CLIENT_DEFAULT_PROTOCOLS:Ljava/util/Set;

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SERVER_DEFAULT_PROTOCOLS:Ljava/util/Set;

    .line 8
    :goto_0
    if-nez p0, :cond_1

    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 17
    move-result v1

    .line 18
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 24
    move-result-object p0

    .line 25
    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_3

    .line 31
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/String;

    .line 37
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SUPPORTED_PROTOCOLS_SET:Ljava/util/Set;

    .line 39
    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 45
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    .line 51
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 54
    move-result-object p0

    .line 55
    check-cast p0, [Ljava/lang/String;

    .line 57
    return-object p0
.end method

.method private static doesSupportOcsp()Z
    .locals 7

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->version()I

    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    const-wide/32 v2, 0x10002000

    .line 9
    cmp-long v0, v0, v2

    .line 11
    const/4 v1, 0x0

    .line 12
    if-ltz v0, :cond_2

    .line 14
    const/16 v0, 0x10

    .line 16
    const/4 v2, 0x1

    .line 17
    const-wide/16 v3, -0x1

    .line 19
    :try_start_0
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->make(II)J

    .line 22
    move-result-wide v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 23
    :try_start_1
    invoke-static {v5, v6, v1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->enableOcsp(JZ)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    cmp-long v0, v5, v3

    .line 28
    if-eqz v0, :cond_0

    .line 30
    invoke-static {v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->free(J)I

    .line 33
    :cond_0
    return v2

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_0

    .line 36
    :catchall_1
    move-exception v0

    .line 37
    move-wide v5, v3

    .line 38
    :goto_0
    cmp-long v1, v5, v3

    .line 40
    if-eqz v1, :cond_1

    .line 42
    invoke-static {v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->free(J)I

    .line 45
    :cond_1
    throw v0

    .line 46
    :catch_0
    move-wide v5, v3

    .line 47
    :catch_1
    cmp-long v0, v5, v3

    .line 49
    if-eqz v0, :cond_2

    .line 51
    invoke-static {v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->free(J)I

    .line 54
    :cond_2
    return v1
.end method

.method private static doesSupportProtocol(II)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 p1, 0x2

    .line 6
    :try_start_0
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->make(II)J

    .line 9
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    const-wide/16 v0, -0x1

    .line 12
    cmp-long v0, p0, v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-eqz v0, :cond_1

    .line 17
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->free(J)I

    .line 20
    :cond_1
    return v1

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    throw p0

    .line 23
    :catch_0
    return v0
.end method

.method public static ensureAvailability()V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->UNAVAILABILITY_CAUSE:Ljava/lang/Throwable;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Ljava/lang/UnsatisfiedLinkError;

    .line 8
    const-string v2, "failed to load the required native library"

    .line 10
    invoke-direct {v1, v2}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/Error;

    .line 19
    throw v0
.end method

.method private static initializeTcNative(Ljava/lang/String;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "provided"

    .line 3
    invoke-static {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/Library;->initialize(Ljava/lang/String;Ljava/lang/String;)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static isAlpnSupported()Z
    .locals 4
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->version()I

    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    const-wide/32 v2, 0x10002000

    .line 9
    cmp-long v0, v0, v2

    .line 11
    if-ltz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public static isAvailable()Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->UNAVAILABILITY_CAUSE:Ljava/lang/Throwable;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method static isBoringSSL()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->IS_BORINGSSL:Z

    .line 3
    return v0
.end method

.method public static isCipherSuiteAvailable(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->IS_BORINGSSL:Z

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter;->toOpenSsl(Ljava/lang/String;Z)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    move-object p0, v0

    .line 10
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->AVAILABLE_OPENSSL_CIPHER_SUITES:Ljava/util/Set;

    .line 12
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static isOcspSupported()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SUPPORTS_OCSP:Z

    .line 3
    return v0
.end method

.method static isOptionSupported(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->isAvailable()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 8
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->USE_TASKS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne p0, v0, :cond_0

    .line 13
    return v2

    .line 14
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->isBoringSSL()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_3

    .line 20
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->ASYNC_PRIVATE_KEY_METHOD:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 22
    if-eq p0, v0, :cond_2

    .line 24
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->PRIVATE_KEY_METHOD:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 26
    if-eq p0, v0, :cond_2

    .line 28
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->CERTIFICATE_COMPRESSION_ALGORITHMS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 30
    if-eq p0, v0, :cond_2

    .line 32
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->TLS_FALSE_START:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 34
    if-eq p0, v0, :cond_2

    .line 36
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->MAX_CERTIFICATE_LIST_BYTES:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 38
    if-ne p0, v0, :cond_1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return v1

    .line 42
    :cond_2
    :goto_0
    return v2

    .line 43
    :cond_3
    return v1
.end method

.method static isSessionCacheSupported()Z
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->version()I

    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    const-wide/32 v2, 0x10100000

    .line 9
    cmp-long v0, v0, v2

    .line 11
    if-ltz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method static isTlsv13Supported()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->TLSV13_SUPPORTED:Z

    .line 3
    return v0
.end method

.method private static loadTcNative()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->normalizedOs()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->normalizedArch()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 11
    const/4 v3, 0x5

    .line 12
    invoke-direct {v2, v3}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 15
    const-string v3, "linux"

    .line 17
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v3

    .line 21
    const/16 v4, 0x5f

    .line 23
    const-string v5, "netty_tcnative_"

    .line 25
    if-eqz v3, :cond_1

    .line 27
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->normalizedLinuxClassifiers()Ljava/util/Set;

    .line 30
    move-result-object v3

    .line 31
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 34
    move-result-object v3

    .line 35
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_0

    .line 41
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Ljava/lang/String;

    .line 47
    new-instance v7, Ljava/lang/StringBuilder;

    .line 49
    invoke-direct {v7, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    const-string v8, "_"

    .line 63
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    move-result-object v6

    .line 73
    invoke-interface {v2, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 76
    goto :goto_0

    .line 77
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 79
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    move-result-object v3

    .line 95
    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 98
    new-instance v3, Ljava/lang/StringBuilder;

    .line 100
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    const-string v0, "_fedora"

    .line 114
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    move-result-object v0

    .line 121
    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 124
    goto :goto_1

    .line 125
    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 127
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 130
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 136
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    move-result-object v0

    .line 143
    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 146
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 148
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 151
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    move-result-object v0

    .line 158
    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 161
    const-string v0, "netty_tcnative"

    .line 163
    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 166
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;

    .line 168
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getClassLoader(Ljava/lang/Class;)Ljava/lang/ClassLoader;

    .line 171
    move-result-object v0

    .line 172
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    .line 174
    invoke-interface {v2, v1}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 177
    move-result-object v1

    .line 178
    check-cast v1, [Ljava/lang/String;

    .line 180
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/NativeLibraryLoader;->loadFirstAvailable(Ljava/lang/ClassLoader;[Ljava/lang/String;)V

    .line 183
    return-void
.end method

.method static memoryAddress(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hasMemoryAddress()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->memoryAddress()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/Buffer;->address(Ljava/nio/ByteBuffer;)J

    .line 24
    move-result-wide v0

    .line 25
    return-wide v0
.end method

.method private static protocols(Ljava/lang/String;)Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->get(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    if-eqz p0, :cond_0

    .line 8
    new-instance v0, Ljava/util/HashSet;

    .line 10
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 13
    const-string v1, ","

    .line 15
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    array-length v1, p0

    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-ge v2, v1, :cond_0

    .line 23
    aget-object v3, p0, v2

    .line 25
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 32
    add-int/lit8 v2, v2, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-object v0
.end method

.method static releaseIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->refCnt()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 7
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    .line 10
    :cond_0
    return-void
.end method

.method static selfSignedCertificate()Ljava/security/cert/X509Certificate;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/cert/CertificateException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->X509_CERT_FACTORY:Ljava/security/cert/CertificateFactory;

    .line 3
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 5
    const-string v2, "-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----"

    .line 7
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->US_ASCII:Ljava/nio/charset/Charset;

    .line 9
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v1, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 16
    invoke-virtual {v0, v1}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/security/cert/X509Certificate;

    .line 22
    return-object v0
.end method

.method public static supportsHostnameValidation()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->isAvailable()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static supportsKeyManagerFactory()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->SUPPORTS_KEYMANAGER_FACTORY:Z

    .line 3
    return v0
.end method

.method public static unavailabilityCause()Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->UNAVAILABILITY_CAUSE:Ljava/lang/Throwable;

    .line 3
    return-object v0
.end method

.method static useKeyManagerFactory()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->USE_KEYMANAGER_FACTORY:Z

    .line 3
    return v0
.end method

.method public static version()I
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->isAvailable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->version()I

    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, -0x1

    .line 13
    return v0
.end method

.method public static versionString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->isAvailable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->versionString()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method
