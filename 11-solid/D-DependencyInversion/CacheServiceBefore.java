package solid.dip;

/**
 * EXEMPLO 8: Sistema de Cache
 * 
 * VIOLAÇÃO DO DIP: A class CacheService depende diretamente
 * de RedisCache e JsonSerializer em vez de abstrações
 */
class RedisCache {
    public void set(String key, String value) {
        System.out.println("Redis SET " + key + " = " + value);
    }
    
    public String get(String key) {
        System.out.println("Redis GET " + key);
        return "valor do cache";
    }
}

class JsonSeria lizer {
    public String serialize(Object obj) {
        System.out.println("Serializando para JSON...");
        return "{\"data\": \"valor\"}";
    }
    
    public Object deserialize(String json) {
        System.out.println("Desserializando JSON...");
        return new Object();
    }
}

class CacheService {
    private RedisCache cache;
    private JsonSerializer serializer;
    
    public CacheService() {
        // VIOLAÇÃO: Dependências criadas diretamente
        this.cache = new RedisCache();
        this.serializer = new JsonSerializer();
    }
    
    public void cacheData(String key, Object data) {
        String json = serializer.serialize(data);
        cache.set(key, json);
    }
    
    public Object getData(String key) {
        String json = cache.get(key);
        return serializer.deserialize(json);
    }
}

public class CacheServiceBefore {
    public static void main(String[] args) {
        CacheService service = new CacheService();
        service.cacheData("user:1", new Object());
        service.getData("user:1");
    }
}
