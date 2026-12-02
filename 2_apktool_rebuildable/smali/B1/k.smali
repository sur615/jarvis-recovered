.class public final LB1/k;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:LB1/n;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/Object;

.field public e:LB1/e;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LB1/n;

.field public h:I


# direct methods
.method public constructor <init>(LB1/n;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LB1/k;->g:LB1/n;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LB1/k;->f:Ljava/lang/Object;

    iget p1, p0, LB1/k;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LB1/k;->h:I

    iget-object p1, p0, LB1/k;->g:LB1/n;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LB1/n;->e(Ljava/lang/String;Lk2/l;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
