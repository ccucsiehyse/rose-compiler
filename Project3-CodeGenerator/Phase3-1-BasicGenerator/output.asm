	.data
S:	.word 	0
I:	.word 	0

	.text
main:
	li  	$v0, 5		# read I
	syscall
	la  	$t0, I
	sw  	$v0, 0($t0)
	li  	$t0, 0
	la  	$t1, S
	sw  	$t0, 0($t1)
	la  	$t0, S
	lw  	$t0, 0($t0)
	la  	$t1, I
	lw  	$t1, 0($t1)
	add 	$t0, $t0, $t1
	la  	$t1, S
	sw  	$t0, 0($t1)
	la  	$t0, S
	lw  	$t0, 0($t0)
	move 	$a0, $t0
	li  	$v0, 1
	syscall
	li  	$v0, 10		# exit;
	syscall
