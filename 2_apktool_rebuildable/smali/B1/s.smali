.class public final LB1/s;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LB2/d;

.field public static final b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public static final c:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, LB2/e;->a()LB2/d;

    move-result-object v0

    sput-object v0, LB1/s;->a:LB2/d;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    sput-object v0, LB1/s;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    sput-object v0, LB1/s;->c:Ljava/util/concurrent/atomic/AtomicLong;

    return-void
.end method

.method public static a()V
    .locals 2

    const-string v0, "SerializedActionExec"

    const-string v1, "Cancelling all active/pending UI actions"

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, LB1/s;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    sget-object v0, LB1/s;->c:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    return-void
.end method

.method public static b(Ljava/lang/String;Ljava/lang/Long;Lk2/l;Ld2/c;)Ljava/lang/Object;
    .locals 10

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    :goto_0
    move-wide v3, v0

    goto :goto_1

    :cond_0
    sget-object p1, LB1/s;->c:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v0

    goto :goto_0

    :goto_1
    sget-object p1, Lt2/C;->b:LA2/d;

    new-instance v0, LB1/r;

    const/4 v9, 0x0

    const-wide/16 v6, 0x3a98

    move-object v2, v0

    move-object v5, p0

    move-object v8, p2

    invoke-direct/range {v2 .. v9}, LB1/r;-><init>(JLjava/lang/String;JLk2/l;Lb2/d;)V

    invoke-static {p1, v0, p3}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
