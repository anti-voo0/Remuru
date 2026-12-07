.class public final synthetic Ly/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroid/content/pm/ResolveInfo;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/CharSequence;

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroid/content/pm/ResolveInfo;ZLjava/lang/CharSequence;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Ly/d;->a:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Ly/d;->b:Landroid/content/pm/ResolveInfo;

    .line 8
    iput-boolean p3, p0, Ly/d;->c:Z

    .line 10
    iput-object p4, p0, Ly/d;->d:Ljava/lang/CharSequence;

    .line 12
    iput-wide p5, p0, Ly/d;->e:J

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Ly/d;->a:Landroid/content/Context;

    .line 3
    iget-object v1, p0, Ly/d;->b:Landroid/content/pm/ResolveInfo;

    .line 5
    iget-boolean v2, p0, Ly/d;->c:Z

    .line 7
    iget-object v3, p0, Ly/d;->d:Ljava/lang/CharSequence;

    .line 9
    iget-wide v4, p0, Ly/d;->e:J

    .line 11
    move-object v6, p1

    .line 12
    check-cast v6, La0/h;

    .line 14
    invoke-static/range {v0 .. v6}, Ly/e;->a(Landroid/content/Context;Landroid/content/pm/ResolveInfo;ZLjava/lang/CharSequence;JLa0/h;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
