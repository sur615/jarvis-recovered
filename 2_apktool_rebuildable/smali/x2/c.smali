.class public abstract Lx2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[Lb2/d;

.field public static final b:LZ/p;

.field public static final c:LZ/p;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    const/4 v0, 0x0

    new-array v0, v0, [Lb2/d;

    sput-object v0, Lx2/c;->a:[Lb2/d;

    new-instance v0, LZ/p;

    const-string v1, "NULL"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx2/c;->b:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "UNINITIALIZED"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx2/c;->c:LZ/p;

    return-void
.end method

.method public static final a(Lw2/e;[Lw2/d;Lk2/q;Ld2/c;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lx2/q;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p2, p0, v1}, Lx2/q;-><init>([Lw2/d;Lk2/q;Lw2/e;Lb2/d;)V

    new-instance p0, Lx2/s;

    invoke-interface {p3}, Lb2/d;->getContext()Lb2/i;

    move-result-object p1

    invoke-direct {p0, p3, p1}, Ly2/t;-><init>(Lb2/d;Lb2/i;)V

    invoke-static {p0, p0, v0}, Lv2/s;->c(Ly2/t;Ly2/t;Lk2/p;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lc2/a;->b:Lc2/a;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LX1/j;->a:LX1/j;

    return-object p0
.end method

.method public static final b(Lb2/i;Ljava/lang/Object;Ljava/lang/Object;Lk2/p;Lb2/d;)Ljava/lang/Object;
    .locals 2

    invoke-static {p0, p2}, Ly2/a;->m(Lb2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    :try_start_0
    new-instance v0, Lx2/B;

    invoke-direct {v0, p4, p0}, Lx2/B;-><init>(Lb2/d;Lb2/i;)V

    instance-of v1, p3, Ld2/a;

    if-nez v1, :cond_0

    invoke-static {p3, p1, v0}, LK2/d;->t0(Lk2/p;Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 v1, 0x2

    invoke-static {v1, p3}, Lkotlin/jvm/internal/w;->a(ILjava/lang/Object;)V

    invoke-interface {p3, p1, v0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-static {p0, p2}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    sget-object p0, Lc2/a;->b:Lc2/a;

    if-ne p1, p0, :cond_1

    const-string p0, "frame"

    invoke-static {p0, p4}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_1
    return-object p1

    :goto_1
    invoke-static {p0, p2}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    throw p1
.end method
