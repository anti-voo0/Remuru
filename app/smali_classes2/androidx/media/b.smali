.class public Landroidx/media/b;
.super Ljava/lang/Object;
.source "MediaBrowserProtocol.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field public static final A:I = 0x1

.field public static final B:I = 0x1

.field public static final C:I = 0x2

.field public static final D:I = 0x3

.field public static final E:I = 0x4

.field public static final F:I = 0x5

.field public static final G:I = 0x6

.field public static final H:I = 0x7

.field public static final I:I = 0x8

.field public static final J:I = 0x9

.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field public static final d:Ljava/lang/String;

.field public static final e:Ljava/lang/String;

.field public static final f:Ljava/lang/String;

.field public static final g:Ljava/lang/String;

.field public static final h:Ljava/lang/String;

.field public static final i:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;

.field public static final m:Ljava/lang/String;

.field public static final n:Ljava/lang/String;

.field public static final o:Ljava/lang/String;

.field public static final p:Ljava/lang/String;

.field public static final q:Ljava/lang/String;

.field public static final r:Ljava/lang/String;

.field public static final s:Ljava/lang/String;

.field public static final t:I = 0x1

.field public static final u:I = 0x2

.field public static final v:I = 0x2

.field public static final w:I = 0x1

.field public static final x:I = 0x2

.field public static final y:I = 0x3

.field public static final z:I = 0x1


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "data_callback_token"

    sput-object v0, Landroidx/media/b;->a:Ljava/lang/String;

    const-string v0, "data_calling_uid"

    sput-object v0, Landroidx/media/b;->b:Ljava/lang/String;

    const-string v0, "data_calling_pid"

    sput-object v0, Landroidx/media/b;->c:Ljava/lang/String;

    const-string v0, "data_media_item_id"

    sput-object v0, Landroidx/media/b;->d:Ljava/lang/String;

    const-string v0, "data_media_item_list"

    sput-object v0, Landroidx/media/b;->e:Ljava/lang/String;

    const-string v0, "data_media_session_token"

    sput-object v0, Landroidx/media/b;->f:Ljava/lang/String;

    const-string v0, "data_options"

    sput-object v0, Landroidx/media/b;->g:Ljava/lang/String;

    const-string v0, "data_notify_children_changed_options"

    sput-object v0, Landroidx/media/b;->h:Ljava/lang/String;

    const-string v0, "data_package_name"

    sput-object v0, Landroidx/media/b;->i:Ljava/lang/String;

    const-string v0, "data_result_receiver"

    sput-object v0, Landroidx/media/b;->j:Ljava/lang/String;

    const-string v0, "data_root_hints"

    sput-object v0, Landroidx/media/b;->k:Ljava/lang/String;

    const-string v0, "data_search_extras"

    sput-object v0, Landroidx/media/b;->l:Ljava/lang/String;

    const-string v0, "data_search_query"

    sput-object v0, Landroidx/media/b;->m:Ljava/lang/String;

    const-string v0, "data_custom_action"

    sput-object v0, Landroidx/media/b;->n:Ljava/lang/String;

    const-string v0, "data_custom_action_extras"

    sput-object v0, Landroidx/media/b;->o:Ljava/lang/String;

    const-string v0, "extra_client_version"

    sput-object v0, Landroidx/media/b;->p:Ljava/lang/String;

    const-string v0, "extra_service_version"

    sput-object v0, Landroidx/media/b;->q:Ljava/lang/String;

    const-string v0, "extra_messenger"

    sput-object v0, Landroidx/media/b;->r:Ljava/lang/String;

    const-string v0, "extra_session_binder"

    sput-object v0, Landroidx/media/b;->s:Ljava/lang/String;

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
