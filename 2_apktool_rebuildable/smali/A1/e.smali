.class public final LA1/e;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LU0/e;

.field public d:I


# direct methods
.method public constructor <init>(LU0/e;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LA1/e;->c:LU0/e;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LA1/e;->b:Ljava/lang/Object;

    iget p1, p0, LA1/e;->d:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LA1/e;->d:I

    iget-object p1, p0, LA1/e;->c:LU0/e;

    invoke-virtual {p1, p0}, LU0/e;->c(Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
