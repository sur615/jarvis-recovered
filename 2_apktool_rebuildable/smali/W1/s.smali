.class public final LW1/s;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public final synthetic b:Lk2/a;


# direct methods
.method public constructor <init>(Lk2/a;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LW1/s;->b:Lk2/a;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, LW1/s;

    iget-object v1, p0, LW1/s;->b:Lk2/a;

    invoke-direct {v0, v1, p1}, LW1/s;-><init>(Lk2/a;Lb2/d;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lb2/d;

    invoke-virtual {p0, p1}, LW1/s;->create(Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/s;

    sget-object v0, LX1/j;->a:LX1/j;

    invoke-virtual {p1, v0}, LW1/s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LW1/s;->b:Lk2/a;

    invoke-interface {p1}, Lk2/a;->invoke()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
