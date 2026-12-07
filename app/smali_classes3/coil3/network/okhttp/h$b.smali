.class final synthetic Lcoil3/network/okhttp/h$b;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "OkHttpNetworkFetcher.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcoil3/network/okhttp/h;->v(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lcoil3/network/m$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1000
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/FunctionReferenceImpl;",
        "Lkotlin/jvm/functions/Function0<",
        "Lokhttp3/b0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Lcoil3/network/okhttp/h$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcoil3/network/okhttp/h$b;

    .line 3
    invoke-direct {v0}, Lcoil3/network/okhttp/h$b;-><init>()V

    .line 6
    sput-object v0, Lcoil3/network/okhttp/h$b;->a:Lcoil3/network/okhttp/h$b;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 6

    .prologue
    .line 1
    const-string v4, "<init>()V"

    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const-class v2, Lokhttp3/b0;

    .line 7
    const-string v3, "<init>"

    .line 9
    move-object v0, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/FunctionReferenceImpl;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final i()Lokhttp3/b0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lokhttp3/b0;

    .line 3
    invoke-direct {v0}, Lokhttp3/b0;-><init>()V

    .line 6
    return-object v0
.end method

.method public invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lokhttp3/b0;

    .line 3
    invoke-direct {v0}, Lokhttp3/b0;-><init>()V

    .line 6
    return-object v0
.end method
