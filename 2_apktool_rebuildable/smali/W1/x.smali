.class public final LW1/x;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:J


# direct methods
.method public constructor <init>(JLb2/d;)V
    .locals 0

    iput-wide p1, p0, LW1/x;->c:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance v0, LW1/x;

    iget-wide v1, p0, LW1/x;->c:J

    invoke-direct {v0, v1, v2, p2}, LW1/x;-><init>(JLb2/d;)V

    iput-object p1, v0, LW1/x;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LA1/i;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LW1/x;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/x;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/x;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LW1/x;->b:Ljava/lang/Object;

    check-cast p1, LA1/i;

    iget-wide v0, p1, LA1/i;->a:J

    iget-wide v2, p0, LW1/x;->c:J

    cmp-long p1, v0, v2

    if-lez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
