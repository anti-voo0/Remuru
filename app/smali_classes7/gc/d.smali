.class public final synthetic Lgc/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lokhttp3/r$c;


# instance fields
.field public final synthetic a:Lokhttp3/r;


# direct methods
.method public synthetic constructor <init>(Lokhttp3/r;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lgc/d;->a:Lokhttp3/r;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lokhttp3/e;)Lokhttp3/r;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lgc/d;->a:Lokhttp3/r;

    .line 3
    invoke-static {v0, p1}, Lgc/f;->a(Lokhttp3/r;Lokhttp3/e;)Lokhttp3/r;

    .line 6
    return-object v0
.end method
