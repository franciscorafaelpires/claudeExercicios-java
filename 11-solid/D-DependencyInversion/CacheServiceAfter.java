package solid.dip;

/**
 * EXEMPLO 8: Sistema de Cache - APLICANDO DIP
 * 
 * SOLUÇÃO: CacheService depende de abstrações
 * (CacheStore e Serializer) em vez de implementações concretas
 */

// Abstrações
interface CacheStore {
    void set(String key, String value);
    String get(String key);
}

interface Serializer {
    String serialize(Object obj);
    Object deserialize(String data);
}

// Implementações concretas de CacheStore
class RedisCache implements CacheStore {
    public void set(String key, String value) {
        System.out.println("Redis SET " + key + " = " + value);
    }
    
    public String get(String key) {
        System.out.println("Redis GET " + key);
        return "valor do Redis";
    }
}

class MemcachedCache implements CacheStore {
    public void set(String key, String value) {
        System.out.println("Memcached SET " + key + " = " + value);
    }
    
    public String get(String key) {
        System.out.println("Memcached GET " + key);
        return "valor do Memcached";
    }
}

class InMemoryCache implements CacheStore {
    private java.util.Map<String, String> storage = new java.util.HashMap<>();
    
    public void set(String key, String value) {
        System.out.println("InMemory SET " + key + " = " + value);
        storage.put(key, value);
    }
    
    public String get(String key) {
        System.out.println("InMemory GET " + key);
        return storage.get(key);
    }
}

// Implementações concretas de Serializer
class JsonSerializer implements Serializer {
    public String serialize(Object obj) {
        System.out.println("Serializando para JSON...");
        return "{\"data\": \"valor\"}";
    }
    
    public Object deserialize(String data) {
        System.out.println("Desserializando JSON...");
        return new Object();
    }
}

class XmlSerializer implements Serializer {
    public String serialize(Object obj) {
        System.out.println("Serializando para XML...");
        return "<data>valor</data>";
    }
    
    public Object deserialize(String data) {
        System.out.println("Desserializando XML...");
        return new Object();
    }
}

class BinarySerializer implements Serializer {
    public String serialize(Object obj) {
        System.out.println("Serializando para binário...");
        return "dados_binarios";
    }
    
    public Object deserialize(String data) {
        System.out.println("Desserializando binário...");
        return new Object();
    }
}

// Classe de alto nível
class CacheService {
    private CacheStore cache;
    private Serializer serializer;
    
    // DIP: Injeção de dependência via construtor
    public CacheService(CacheStore cache, Serializer serializer) {
        this.cache = cache;
        this.serializer = serializer;
    }
    
    public void cacheData(String key, Object data) {
        String serialized = serializer.serialize(data);
        cache.set(key, serialized);
    }
    
    public Object getData(String key) {
        String data = cache.get(key);
        return serializer.deserialize(data);
    }
}

public class CacheServiceAfter {
    public static void main(String[] args) {
        // Combinações diferentes
        CacheService redisJson = new CacheService(
            new RedisCache(), 
            new JsonSerializer()
        );
        
        CacheService memcachedXml = new CacheService(
            new MemcachedCache(), 
            new XmlSerializer()
        );
        
        CacheService inMemoryBinary = new CacheService(
            new InMemoryCache(), 
            new BinarySerializer()
        );
        
        System.out.println("=== Redis + JSON ===");
        redisJson.cacheData("user:1", new Object());
        redisJson.getData("user:1");
        
        System.out.println("\n=== Memcached + XML ===");
        memcachedXml.cacheData("user:2", new Object());
        memcachedXml.getData("user:2");
        
        System.out.println("\n=== InMemory + Binary ===");
        inMemoryBinary.cacheData("user:3", new Object());
        inMemoryBinary.getData("user:3");
    }
}
