.class public final LB1/i;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:LB1/n;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LB1/n;

.field public e:I


# direct methods
.method public constructor <init>(LB1/n;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LB1/i;->d:LB1/n;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LB1/i;->c:Ljava/lang/Object;

    iget p1, p0, LB1/i;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LB1/i;->e:I

    iget-object p1, p0, LB1/i;->d:LB1/n;

    invoke-virtual {p1, p0}, LB1/n;->a(Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
