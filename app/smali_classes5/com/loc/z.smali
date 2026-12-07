.class public final Lcom/loc/z;
.super Ljava/lang/Object;
.source "AAIDCache.java"


# static fields
.field private static a:Ljava/lang/String;

.field private static b:Ljava/lang/String;

.field private static c:Ljava/lang/String;

.field private static d:Ljava/lang/String;

.field private static e:Ljava/lang/String;

.field private static f:Ljava/lang/String;

.field private static g:Ljava/lang/String;

.field private static h:Ljava/lang/String;

.field private static i:Ljava/lang/String;

.field private static j:Ljava/lang/String;

.field private static k:Ljava/lang/String;

.field private static l:Ljava/lang/String;

.field private static m:Ljava/lang/String;

.field private static n:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "IVVVJRA=="

    sput-object v0, Lcom/loc/z;->a:Ljava/lang/String;

    const-string v0, "IT0FJRA=="

    sput-object v0, Lcom/loc/z;->b:Ljava/lang/String;

    const-string v0, "IQUFJRA=="

    sput-object v0, Lcom/loc/z;->c:Ljava/lang/String;

    const-string v0, "IYWR1dA=="

    sput-object v0, Lcom/loc/z;->d:Ljava/lang/String;

    const-string v0, "IVUFCQw=="

    sput-object v0, Lcom/loc/z;->e:Ljava/lang/String;

    const-string v0, "QUkVTRVRUT0tFTg=="

    sput-object v0, Lcom/loc/z;->f:Ljava/lang/String;

    const-string v0, "IS0VZVDE="

    sput-object v0, Lcom/loc/z;->g:Ljava/lang/String;

    const-string v0, "IS0VZVDI="

    sput-object v0, Lcom/loc/z;->h:Ljava/lang/String;

    const-string v0, "IS0VZVDM="

    sput-object v0, Lcom/loc/z;->i:Ljava/lang/String;

    const-string v0, "IS0VZUzE="

    sput-object v0, Lcom/loc/z;->j:Ljava/lang/String;

    const-string v0, "IS0VZUzI="

    sput-object v0, Lcom/loc/z;->k:Ljava/lang/String;

    const-string v0, "IS0VZUzM="

    sput-object v0, Lcom/loc/z;->l:Ljava/lang/String;

    const-string v0, "IS0VZUzQ="

    sput-object v0, Lcom/loc/z;->m:Ljava/lang/String;

    const-string v0, "IR0FJRA=="

    sput-object v0, Lcom/loc/z;->n:Ljava/lang/String;

    .line 1
    return-void
.end method

.method public static a(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->a:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static a(Landroid/content/Context;J)V
    .locals 1

    .prologue
    .line 2
    const-string v0, "open_common"

    invoke-static {p0, v0}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    sget-object v0, Lcom/loc/z;->d:Ljava/lang/String;

    invoke-interface {p0, v0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    invoke-static {p0}, Lcom/loc/be;->a(Landroid/content/SharedPreferences$Editor;)V

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 3
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->a:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static b(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->b:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static b(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->b:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static c(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->c:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->c:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static d(Landroid/content/Context;)J
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lcom/loc/z;->d:Ljava/lang/String;

    const-wide/16 v1, 0x0

    const-string v3, "open_common"

    invoke-static {p0, v3, v0, v1, v2}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;J)J

    move-result-wide v0

    return-wide v0
.end method

.method public static d(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->e:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static e(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->e:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static e(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->f:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static f(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->f:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static f(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->g:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static g(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->g:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static g(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->h:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static h(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->h:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static h(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->i:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static i(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->i:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static i(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->j:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static j(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->j:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static j(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->k:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static k(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->k:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static k(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->l:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static l(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->l:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static l(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->m:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static m(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->m:Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static m(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 2
    const-string v0, "open_common"

    sget-object v1, Lcom/loc/z;->n:Ljava/lang/String;

    invoke-static {p0, v0, v1, p1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static n(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "open_common"

    .line 3
    sget-object v1, Lcom/loc/z;->n:Ljava/lang/String;

    .line 5
    invoke-static {p0, v0, v1}, Lcom/loc/be;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
