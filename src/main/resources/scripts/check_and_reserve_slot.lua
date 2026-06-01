-- check_and_reserve_slot.lua
-- 原子性预约槽位检查与扣减
-- KEYS[1] = appointment:slot:{instructorId}  (Redis Set)
-- ARGV[1] = "{startEpoch}-{endEpoch}"         (时间槽标记)
-- ARGV[2] = TTL(秒)                            (槽位过期时间)
-- 返回: 1=扣减成功, 0=冲突(已被占用), -1=参数错误

if #KEYS == 0 or #ARGV < 2 then
    return -1
end

local result = redis.call('SADD', KEYS[1], ARGV[1])

if result == 1 then
    redis.call('EXPIRE', KEYS[1], tonumber(ARGV[2]))
    return 1
end

return 0
