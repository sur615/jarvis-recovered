.class public final LB1/m;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:LB1/n;

.field public c:Lk2/q;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LB1/n;

.field public i:I


# direct methods
.method public constructor <init>(LB1/n;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LB1/m;->h:LB1/n;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LB1/m;->g:Ljava/lang/Object;

    iget p1, p0, LB1/m;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LB1/m;->i:I

    const/4 p1, 0x0

    iget-object v0, p0, LB1/m;->h:LB1/n;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1, p0}, LB1/n;->w(ILk2/q;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
