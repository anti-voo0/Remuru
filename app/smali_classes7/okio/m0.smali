.class public final Lokio/m0;
.super Ljava/lang/Object;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "okio/n0",
        "okio/o0",
        "okio/p0"
    }
    d2 = {}
    k = 0x4
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Ljava/io/File;)Lokio/a1;
    .locals 0
    .param p0    # Ljava/io/File;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/n0;->b(Ljava/io/File;)Lokio/a1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Ljava/lang/ClassLoader;)Lokio/v;
    .locals 0
    .param p0    # Ljava/lang/ClassLoader;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/n0;->c(Ljava/lang/ClassLoader;)Lokio/v;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c()Lokio/a1;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "blackhole"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lokio/k;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-object v0
.end method

.method public static final d(Lokio/a1;)Lokio/m;
    .locals 0
    .param p0    # Lokio/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/o0;->b(Lokio/a1;)Lokio/m;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final e(Lokio/c1;)Lokio/n;
    .locals 0
    .param p0    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/o0;->c(Lokio/c1;)Lokio/n;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final f(Lokio/a1;Ljavax/crypto/Cipher;)Lokio/p;
    .locals 0
    .param p0    # Lokio/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljavax/crypto/Cipher;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/n0;->d(Lokio/a1;Ljavax/crypto/Cipher;)Lokio/p;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final g(Lokio/c1;Ljavax/crypto/Cipher;)Lokio/q;
    .locals 0
    .param p0    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljavax/crypto/Cipher;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/n0;->e(Lokio/c1;Ljavax/crypto/Cipher;)Lokio/q;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final h(Lokio/a1;Ljava/security/MessageDigest;)Lokio/c0;
    .locals 0
    .param p0    # Lokio/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/security/MessageDigest;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/n0;->f(Lokio/a1;Ljava/security/MessageDigest;)Lokio/c0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final i(Lokio/a1;Ljavax/crypto/Mac;)Lokio/c0;
    .locals 0
    .param p0    # Lokio/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljavax/crypto/Mac;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/n0;->g(Lokio/a1;Ljavax/crypto/Mac;)Lokio/c0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final j(Lokio/c1;Ljava/security/MessageDigest;)Lokio/d0;
    .locals 0
    .param p0    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/security/MessageDigest;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/n0;->h(Lokio/c1;Ljava/security/MessageDigest;)Lokio/d0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final k(Lokio/c1;Ljavax/crypto/Mac;)Lokio/d0;
    .locals 0
    .param p0    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljavax/crypto/Mac;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/n0;->i(Lokio/c1;Ljavax/crypto/Mac;)Lokio/d0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final l(Ljava/lang/AssertionError;)Z
    .locals 0
    .param p0    # Ljava/lang/AssertionError;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Lokio/n0;->j(Ljava/lang/AssertionError;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final m(Lokio/v;Lokio/s0;)Lokio/v;
    .locals 0
    .param p0    # Lokio/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/p0;->a(Lokio/v;Lokio/s0;)Lokio/v;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final n(Ljava/io/File;)Lokio/a1;
    .locals 0
    .param p0    # Ljava/io/File;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/n0;->k(Ljava/io/File;)Lokio/a1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final o(Ljava/io/File;Z)Lokio/a1;
    .locals 0
    .param p0    # Ljava/io/File;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/n0;->l(Ljava/io/File;Z)Lokio/a1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final p(Ljava/io/OutputStream;)Lokio/a1;
    .locals 0
    .param p0    # Ljava/io/OutputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/n0;->m(Ljava/io/OutputStream;)Lokio/a1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final q(Ljava/net/Socket;)Lokio/a1;
    .locals 0
    .param p0    # Ljava/net/Socket;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/n0;->n(Ljava/net/Socket;)Lokio/a1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final varargs r(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/a1;
    .locals 0
    .param p0    # Ljava/nio/file/Path;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [Ljava/nio/file/OpenOption;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/n0;->o(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/a1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic s(Ljava/io/File;ZILjava/lang/Object;)Lokio/a1;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lokio/n0;->p(Ljava/io/File;ZILjava/lang/Object;)Lokio/a1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final t(Ljava/io/File;)Lokio/c1;
    .locals 0
    .param p0    # Ljava/io/File;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/n0;->q(Ljava/io/File;)Lokio/c1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final u(Ljava/io/InputStream;)Lokio/c1;
    .locals 0
    .param p0    # Ljava/io/InputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/n0;->r(Ljava/io/InputStream;)Lokio/c1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final v(Ljava/net/Socket;)Lokio/c1;
    .locals 0
    .param p0    # Ljava/net/Socket;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lokio/n0;->s(Ljava/net/Socket;)Lokio/c1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final varargs w(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/c1;
    .locals 0
    .param p0    # Ljava/nio/file/Path;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [Ljava/nio/file/OpenOption;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/n0;->t(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/c1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final x(Ljava/io/Closeable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/io/Closeable;",
            "R:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+TR;>;)TR;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lokio/o0;->d(Ljava/io/Closeable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
