.class public final synthetic Li4/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Ljava/lang/Class;

.field public final synthetic b:Ljava/lang/reflect/Method;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;Ljava/lang/reflect/Method;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Li4/a;->a:Ljava/lang/Class;

    .line 6
    iput-object p2, p0, Li4/a;->b:Ljava/lang/reflect/Method;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Li4/a;->a:Ljava/lang/Class;

    .line 3
    iget-object v1, p0, Li4/a;->b:Ljava/lang/reflect/Method;

    .line 5
    invoke-static {v0, v1}, Li4/b;->a(Ljava/lang/Class;Ljava/lang/reflect/Method;)Z

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
