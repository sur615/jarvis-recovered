.class public abstract Lv2/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv2/n;

.field public static final b:I

.field public static final c:I

.field public static final d:LZ/p;

.field public static final e:LZ/p;

.field public static final f:LZ/p;

.field public static final g:LZ/p;

.field public static final h:LZ/p;

.field public static final i:LZ/p;

.field public static final j:LZ/p;

.field public static final k:LZ/p;

.field public static final l:LZ/p;

.field public static final m:LZ/p;

.field public static final n:LZ/p;

.field public static final o:LZ/p;

.field public static final p:LZ/p;

.field public static final q:LZ/p;

.field public static final r:LZ/p;

.field public static final s:LZ/p;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, Lv2/n;

    const-wide/16 v1, -0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Lv2/n;-><init>(JLv2/n;Lv2/e;I)V

    sput-object v6, Lv2/g;->a:Lv2/n;

    const-string v0, "kotlinx.coroutines.bufferedChannel.segmentSize"

    const/16 v1, 0x20

    const/4 v2, 0x0

    const/16 v3, 0xc

    invoke-static {v0, v1, v2, v2, v3}, Ly2/a;->k(Ljava/lang/String;IIII)I

    move-result v0

    sput v0, Lv2/g;->b:I

    const-string v0, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations"

    const/16 v1, 0x2710

    invoke-static {v0, v1, v2, v2, v3}, Ly2/a;->k(Ljava/lang/String;IIII)I

    move-result v0

    sput v0, Lv2/g;->c:I

    new-instance v0, LZ/p;

    const-string v1, "BUFFERED"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->d:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "SHOULD_BUFFER"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->e:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "S_RESUMING_BY_RCV"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->f:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "RESUMING_BY_EB"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->g:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "POISONED"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->h:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "DONE_RCV"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->i:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "INTERRUPTED_SEND"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->j:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "INTERRUPTED_RCV"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->k:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "CHANNEL_CLOSED"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->l:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "SUSPEND"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->m:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "SUSPEND_NO_WAITER"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->n:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "FAILED"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->o:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "NO_RECEIVE_RESULT"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->p:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "CLOSE_HANDLER_CLOSED"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->q:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "CLOSE_HANDLER_INVOKED"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->r:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "NO_CLOSE_CAUSE"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lv2/g;->s:LZ/p;

    return-void
.end method

.method public static final a(Lt2/f;Ljava/lang/Object;Lk2/l;)Z
    .locals 0

    invoke-interface {p0, p1, p2}, Lt2/f;->i(Ljava/lang/Object;Lk2/l;)LZ/p;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p0, p1}, Lt2/f;->h(Ljava/lang/Object;)V

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method
