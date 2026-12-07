.class Landroidx/work/impl/model/c0$s;
.super Landroidx/room/y;
.source "WorkSpecDao_Impl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/model/c0;-><init>(Landroidx/room/u1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/y<",
        "Landroidx/work/impl/model/x;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic d:Landroidx/work/impl/model/c0;


# direct methods
.method constructor <init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            "this$0",
            "database"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/model/c0$s;->d:Landroidx/work/impl/model/c0;

    .line 3
    invoke-direct {p0, p2}, Landroidx/room/y;-><init>(Landroidx/room/u1;)V

    .line 6
    return-void
.end method


# virtual methods
.method protected e()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?"

    .line 3
    return-object v0
.end method

.method protected bridge synthetic j(Lv3/i;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Lv3/i;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x1010
        }
        names = {
            "statement",
            "entity"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Landroidx/work/impl/model/x;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/model/c0$s;->n(Lv3/i;Landroidx/work/impl/model/x;)V

    .line 6
    return-void
.end method

.method protected n(Lv3/i;Landroidx/work/impl/model/x;)V
    .locals 5
    .param p1    # Lv3/i;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/model/x;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "statement",
            "entity"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p2, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-interface {p1, v1, v0}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 7
    iget-object v0, p2, Landroidx/work/impl/model/x;->b:Landroidx/work/z0$c;

    .line 9
    invoke-static {v0}, Landroidx/work/impl/model/h0;->k(Landroidx/work/z0$c;)I

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x2

    .line 14
    int-to-long v2, v0

    .line 15
    invoke-interface {p1, v1, v2, v3}, Lv3/f;->G(IJ)V

    .line 18
    const/4 v0, 0x3

    .line 19
    iget-object v1, p2, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 21
    invoke-interface {p1, v0, v1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 24
    const/4 v0, 0x4

    .line 25
    iget-object v1, p2, Landroidx/work/impl/model/x;->d:Ljava/lang/String;

    .line 27
    invoke-interface {p1, v0, v1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 30
    iget-object v0, p2, Landroidx/work/impl/model/x;->e:Landroidx/work/g;

    .line 32
    invoke-static {v0}, Landroidx/work/g;->y(Landroidx/work/g;)[B

    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x5

    .line 37
    invoke-interface {p1, v1, v0}, Lv3/f;->J(I[B)V

    .line 40
    iget-object v0, p2, Landroidx/work/impl/model/x;->f:Landroidx/work/g;

    .line 42
    sget-object v1, Landroidx/work/g;->b:Landroidx/work/g$b;

    .line 44
    invoke-virtual {v1, v0}, Landroidx/work/g$b;->f(Landroidx/work/g;)[B

    .line 47
    move-result-object v0

    .line 48
    const/4 v1, 0x6

    .line 49
    invoke-interface {p1, v1, v0}, Lv3/f;->J(I[B)V

    .line 52
    const/4 v0, 0x7

    .line 53
    iget-wide v1, p2, Landroidx/work/impl/model/x;->g:J

    .line 55
    invoke-interface {p1, v0, v1, v2}, Lv3/f;->G(IJ)V

    .line 58
    const/16 v0, 0x8

    .line 60
    iget-wide v1, p2, Landroidx/work/impl/model/x;->h:J

    .line 62
    invoke-interface {p1, v0, v1, v2}, Lv3/f;->G(IJ)V

    .line 65
    const/16 v0, 0x9

    .line 67
    iget-wide v1, p2, Landroidx/work/impl/model/x;->i:J

    .line 69
    invoke-interface {p1, v0, v1, v2}, Lv3/f;->G(IJ)V

    .line 72
    iget v0, p2, Landroidx/work/impl/model/x;->k:I

    .line 74
    int-to-long v0, v0

    .line 75
    const/16 v2, 0xa

    .line 77
    invoke-interface {p1, v2, v0, v1}, Lv3/f;->G(IJ)V

    .line 80
    iget-object v0, p2, Landroidx/work/impl/model/x;->l:Landroidx/work/a;

    .line 82
    invoke-static {v0}, Landroidx/work/impl/model/h0;->a(Landroidx/work/a;)I

    .line 85
    move-result v0

    .line 86
    const/16 v1, 0xb

    .line 88
    int-to-long v2, v0

    .line 89
    invoke-interface {p1, v1, v2, v3}, Lv3/f;->G(IJ)V

    .line 92
    const/16 v0, 0xc

    .line 94
    iget-wide v1, p2, Landroidx/work/impl/model/x;->m:J

    .line 96
    invoke-interface {p1, v0, v1, v2}, Lv3/f;->G(IJ)V

    .line 99
    const/16 v0, 0xd

    .line 101
    iget-wide v1, p2, Landroidx/work/impl/model/x;->n:J

    .line 103
    invoke-interface {p1, v0, v1, v2}, Lv3/f;->G(IJ)V

    .line 106
    const/16 v0, 0xe

    .line 108
    iget-wide v1, p2, Landroidx/work/impl/model/x;->o:J

    .line 110
    invoke-interface {p1, v0, v1, v2}, Lv3/f;->G(IJ)V

    .line 113
    const/16 v0, 0xf

    .line 115
    iget-wide v1, p2, Landroidx/work/impl/model/x;->p:J

    .line 117
    invoke-interface {p1, v0, v1, v2}, Lv3/f;->G(IJ)V

    .line 120
    iget-boolean v0, p2, Landroidx/work/impl/model/x;->q:Z

    .line 122
    const/16 v1, 0x10

    .line 124
    int-to-long v2, v0

    .line 125
    invoke-interface {p1, v1, v2, v3}, Lv3/f;->G(IJ)V

    .line 128
    iget-object v0, p2, Landroidx/work/impl/model/x;->r:Landroidx/work/o0;

    .line 130
    invoke-static {v0}, Landroidx/work/impl/model/h0;->i(Landroidx/work/o0;)I

    .line 133
    move-result v0

    .line 134
    const/16 v1, 0x11

    .line 136
    int-to-long v2, v0

    .line 137
    invoke-interface {p1, v1, v2, v3}, Lv3/f;->G(IJ)V

    .line 140
    invoke-virtual {p2}, Landroidx/work/impl/model/x;->G()I

    .line 143
    move-result v0

    .line 144
    int-to-long v0, v0

    .line 145
    const/16 v2, 0x12

    .line 147
    invoke-interface {p1, v2, v0, v1}, Lv3/f;->G(IJ)V

    .line 150
    invoke-virtual {p2}, Landroidx/work/impl/model/x;->D()I

    .line 153
    move-result v0

    .line 154
    int-to-long v0, v0

    .line 155
    const/16 v2, 0x13

    .line 157
    invoke-interface {p1, v2, v0, v1}, Lv3/f;->G(IJ)V

    .line 160
    const/16 v0, 0x14

    .line 162
    invoke-virtual {p2}, Landroidx/work/impl/model/x;->E()J

    .line 165
    move-result-wide v1

    .line 166
    invoke-interface {p1, v0, v1, v2}, Lv3/f;->G(IJ)V

    .line 169
    invoke-virtual {p2}, Landroidx/work/impl/model/x;->F()I

    .line 172
    move-result v0

    .line 173
    int-to-long v0, v0

    .line 174
    const/16 v2, 0x15

    .line 176
    invoke-interface {p1, v2, v0, v1}, Lv3/f;->G(IJ)V

    .line 179
    invoke-virtual {p2}, Landroidx/work/impl/model/x;->H()I

    .line 182
    move-result v0

    .line 183
    int-to-long v0, v0

    .line 184
    const/16 v2, 0x16

    .line 186
    invoke-interface {p1, v2, v0, v1}, Lv3/f;->G(IJ)V

    .line 189
    invoke-virtual {p2}, Landroidx/work/impl/model/x;->I()Ljava/lang/String;

    .line 192
    move-result-object v0

    .line 193
    const/16 v1, 0x17

    .line 195
    if-nez v0, :cond_0

    .line 197
    invoke-interface {p1, v1}, Lv3/f;->M(I)V

    .line 200
    goto :goto_0

    .line 201
    :cond_0
    invoke-virtual {p2}, Landroidx/work/impl/model/x;->I()Ljava/lang/String;

    .line 204
    move-result-object v0

    .line 205
    invoke-interface {p1, v1, v0}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 208
    :goto_0
    iget-object v0, p2, Landroidx/work/impl/model/x;->j:Landroidx/work/e;

    .line 210
    invoke-virtual {v0}, Landroidx/work/e;->f()Landroidx/work/f0;

    .line 213
    move-result-object v1

    .line 214
    invoke-static {v1}, Landroidx/work/impl/model/h0;->h(Landroidx/work/f0;)I

    .line 217
    move-result v1

    .line 218
    const/16 v2, 0x18

    .line 220
    int-to-long v3, v1

    .line 221
    invoke-interface {p1, v2, v3, v4}, Lv3/f;->G(IJ)V

    .line 224
    invoke-virtual {v0}, Landroidx/work/e;->e()Landroidx/work/impl/utils/d0;

    .line 227
    move-result-object v1

    .line 228
    invoke-static {v1}, Landroidx/work/impl/model/h0;->c(Landroidx/work/impl/utils/d0;)[B

    .line 231
    move-result-object v1

    .line 232
    const/16 v2, 0x19

    .line 234
    invoke-interface {p1, v2, v1}, Lv3/f;->J(I[B)V

    .line 237
    invoke-virtual {v0}, Landroidx/work/e;->i()Z

    .line 240
    move-result v1

    .line 241
    const/16 v2, 0x1a

    .line 243
    int-to-long v3, v1

    .line 244
    invoke-interface {p1, v2, v3, v4}, Lv3/f;->G(IJ)V

    .line 247
    invoke-virtual {v0}, Landroidx/work/e;->j()Z

    .line 250
    move-result v1

    .line 251
    const/16 v2, 0x1b

    .line 253
    int-to-long v3, v1

    .line 254
    invoke-interface {p1, v2, v3, v4}, Lv3/f;->G(IJ)V

    .line 257
    invoke-virtual {v0}, Landroidx/work/e;->h()Z

    .line 260
    move-result v1

    .line 261
    const/16 v2, 0x1c

    .line 263
    int-to-long v3, v1

    .line 264
    invoke-interface {p1, v2, v3, v4}, Lv3/f;->G(IJ)V

    .line 267
    invoke-virtual {v0}, Landroidx/work/e;->k()Z

    .line 270
    move-result v1

    .line 271
    const/16 v2, 0x1d

    .line 273
    int-to-long v3, v1

    .line 274
    invoke-interface {p1, v2, v3, v4}, Lv3/f;->G(IJ)V

    .line 277
    const/16 v1, 0x1e

    .line 279
    invoke-virtual {v0}, Landroidx/work/e;->b()J

    .line 282
    move-result-wide v2

    .line 283
    invoke-interface {p1, v1, v2, v3}, Lv3/f;->G(IJ)V

    .line 286
    const/16 v1, 0x1f

    .line 288
    invoke-virtual {v0}, Landroidx/work/e;->a()J

    .line 291
    move-result-wide v2

    .line 292
    invoke-interface {p1, v1, v2, v3}, Lv3/f;->G(IJ)V

    .line 295
    invoke-virtual {v0}, Landroidx/work/e;->c()Ljava/util/Set;

    .line 298
    move-result-object v0

    .line 299
    invoke-static {v0}, Landroidx/work/impl/model/h0;->j(Ljava/util/Set;)[B

    .line 302
    move-result-object v0

    .line 303
    const/16 v1, 0x20

    .line 305
    invoke-interface {p1, v1, v0}, Lv3/f;->J(I[B)V

    .line 308
    const/16 v0, 0x21

    .line 310
    iget-object p2, p2, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 312
    invoke-interface {p1, v0, p2}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 315
    return-void
.end method
